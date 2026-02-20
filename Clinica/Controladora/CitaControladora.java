package Controladora;

import DAO.CitaDAO;
import ED.LinkedList;
import Entidad.Cita;
import Entidad.Medico;
import Entidad.Paciente;

import java.time.LocalDate;
import java.time.LocalTime;

public class CitaControladora {
    private CitaDAO citaDAO = new CitaDAO();

    public int addCita(Paciente paciente, Medico medico, LocalDate fecha , LocalTime hora, String estado){

        if(fecha.isBefore(LocalDate.now())){
            return 1;
        }

        if(fecha.isEqual(LocalDate.now()) && hora.isBefore(LocalTime.now())){
            return 2;
        }

        if(hora.isBefore(LocalTime.of(7,0)) || hora.isAfter(LocalTime.of(18,0))){
            return 3;
        }


        if(citaDAO.comprobarCitaMedico(medico.getId(),fecha,hora)){
            return 4;
        }

        if (citaDAO.comprobarCitaPaciente(paciente.getId(),fecha,hora)){
            return 5;
        }

        Cita cita = new Cita(paciente,medico,fecha,hora,estado);
        boolean ok = citaDAO.agregarCita(cita);

        if(ok){
            return 0;
        }else {
            return 6;
        }
    }

    public LinkedList<Cita> listarCitas(){
        return citaDAO.obtenerCitas();
    }

    public boolean deleteCita(int id){
        return citaDAO.eliminarCita(id);
    }

    public boolean citaAtendida(int id){
        return citaDAO.marcarCitaAtendida(id);
    }

    public boolean cancelCita(int id){
        return citaDAO.cancelarCita(id);
    }
}
