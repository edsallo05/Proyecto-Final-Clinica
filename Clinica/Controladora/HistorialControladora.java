package Controladora;

import DAO.CitaDAO;
import ED.Stack;
import Entidad.Cita;

public class HistorialControladora {
    CitaDAO citaDAO = new CitaDAO();

    public Stack<Cita> listarHistorial(){
        return citaDAO.obtenerHistorial();
    }
}
