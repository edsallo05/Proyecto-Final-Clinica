package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import DB.ConexionDB;
import ED.LinkedList;
import Entidad.Paciente;

public class PacienteDAO {

    public boolean crearPaciente(Paciente paciente){
        String sql = "INSERT INTO pacientes (nombre, telefono, email) VALUES (?, ?, ?)";

        try(Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,paciente.getNombre());
            ps.setString(2, paciente.getTelefono());
            ps.setString(3, paciente.getEmail());

            int filas = ps.executeUpdate();

            if (filas > 0){
                return true;
            }else {
                return false;
            }
        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizarPaciente(Paciente paciente){
        String sql = "UPDATE pacientes SET nombre = ?, telefono = ?, email = ? WHERE id = ?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, paciente.getNombre());
            ps.setString(2, paciente.getTelefono());
            ps.setString(3, paciente.getEmail());
            ps.setInt(4,paciente.getId());

            int filas = ps.executeUpdate();

            return  filas > 0;

        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    public LinkedList<Paciente> obtenerPacientes(){
        LinkedList<Paciente> pacientes = new LinkedList<>();

        String sql = "SELECT id, nombre, telefono, email FROM pacientes ORDER BY id DESC";

        try (Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet resultSet = ps.executeQuery()){

            while (resultSet.next()){
                Paciente paciente = new Paciente(
                 resultSet.getInt("id"),
                 resultSet.getString("nombre"),
                 resultSet.getString("telefono"),
                 resultSet.getString("email")
                );
                pacientes.add(paciente);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        return pacientes;
    }

    public boolean eliminarPaciente(int id){
        String sql = "DELETE FROM pacientes WHERE id = ?";

        try(Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,id);

            return ps.executeUpdate() > 0;
        }catch (SQLException e){
                e.printStackTrace();
                return false;
        }
    }


}
