package Controladora;

import DAO.CitaDAO;
import DAO.MedicoDAO;
import ED.LinkedList;
import Entidad.Medico;

public class MedicoControladora {
    MedicoDAO medicoDAO = new MedicoDAO();
    CitaDAO citaDAO = new CitaDAO();

    public int addMedico(String nombre,String especialidad){

        if (nombre == null || !nombre.matches("^[a-zA-Z]{2,50}$")){
            return 1;
        }

        if (especialidad == null || !especialidad.matches("^[a-zA-Z]{2,50}$")){
            return 2;
        }

        Medico medico = new Medico(nombre,especialidad);
        boolean estado = medicoDAO.agregarMedico(medico);

        if (estado){
            return 0;
        }else {
            return 3;
        }
    }

    public int updateMedico(int id,String nombre,String especialidad){

        if (nombre == null || !nombre.matches("^[a-zA-Z]{2,50}$")){
            return 1;
        }

        if (especialidad == null || !especialidad.matches("^[a-zA-Z]{2,50}$")){
            return 2;
        }

        Medico medico = new Medico(id,nombre,especialidad);
        boolean estado = medicoDAO.actualizarMedico(medico);

        if (estado){
            return 0;
        }else {
            return 3;
        }
    }

    public boolean check_cita(int id){
        return citaDAO.existenCitaMedico(id);
    }

    public boolean deleteMedico(int id){
        return medicoDAO.eliminarMedico(id);
    }

    public LinkedList<Medico> listarMedicos(){
        return medicoDAO.obtenerMedicos();
    }
}
