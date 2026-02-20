package Controladora;

import DAO.CitaDAO;
import DAO.PacienteDAO;
import ED.LinkedList;
import Entidad.Paciente;

import javax.swing.*;

public class PacienteControladora {
    private PacienteDAO dao_paciente = new PacienteDAO();
    private CitaDAO dao_cita = new CitaDAO();

    public int addPaciente(String nombre,String telefono,String email){

        if (nombre == null || !nombre.matches("^[a-zA-Z]{2,50}$")){
            return 1;
        }

        if (telefono == null || !telefono.matches("^\\d{8,15}$")){
            return 2;
        }

        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")){
            return 3;
        }

        Paciente paciente = new Paciente(nombre,telefono,email);

        boolean estado = dao_paciente.crearPaciente(paciente);

        if (estado){
            return 0;
        }else {
            return 5;
        }
    }

    public int updatePaciente(int id,String nombre,String telefono,String email){

        if (nombre == null || !nombre.matches("^[a-zA-Z]{2,50}$")){
            return 1;
        }

        if (telefono == null || !telefono.matches("^\\d{8,15}$")){
            return 2;
        }

        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")){
            return 3;
        }

        Paciente paciente = new Paciente(id,nombre,telefono,email);

        boolean estado = dao_paciente.actualizarPaciente(paciente);
        System.out.println(estado);

        if (estado){
            return 0;
        }else {
            return 5;
        }
    }

    public LinkedList<Paciente> listarPacientes(){
        PacienteDAO dao = new PacienteDAO();
        LinkedList<Paciente> pacientes = dao.obtenerPacientes();
        return pacientes;
    }

    public boolean deletePaciente(int id){
        boolean estado = dao_paciente.eliminarPaciente(id);
        return estado;
    }

    public boolean check_cita(int id){
        return dao_cita.existenCitaPaciente(id);
    }
}
