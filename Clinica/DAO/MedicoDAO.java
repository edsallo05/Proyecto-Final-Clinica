package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import DB.ConexionDB;
import ED.LinkedList;
import Entidad.Medico;


public class MedicoDAO {

    public boolean agregarMedico(Medico medico){
        String sql = "INSERT INTO medicos (nombre, especialidad) VALUES (?, ?)";

        try(Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,medico.getNombre());
            ps.setString(2, medico.getEspecialidad());

            int filas = ps.executeUpdate();

             return filas > 0;
        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizarMedico(Medico medico){
        String sql = "UPDATE medicos SET nombre = ?, especialidad = ? WHERE id = ?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, medico.getNombre());
            ps.setString(2, medico.getEspecialidad());
            ps.setInt(3,medico.getId());

            int filas = ps.executeUpdate();

            return  filas > 0;

        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    public LinkedList<Medico> obtenerMedicos(){
        LinkedList<Medico> medicos = new LinkedList<>();

        String sql = "SELECT id, nombre, especialidad FROM medicos ORDER BY id DESC";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet resultSet = ps.executeQuery()){

            while (resultSet.next()){
                Medico medico = new Medico(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getString("especialidad")
                );
                medicos.add(medico);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        return medicos;
    }

    public boolean eliminarMedico(int id){
        String sql = "DELETE FROM medicos WHERE id = ?";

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
