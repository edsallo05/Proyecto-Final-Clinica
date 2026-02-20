package DAO;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;

import DB.ConexionDB;
import ED.LinkedList;
import ED.Stack;
import Entidad.Cita;
import Entidad.Medico;
import Entidad.Paciente;

public class CitaDAO {

    public boolean agregarCita(Cita cita){
        String sql = "INSERT INTO citas (paciente_id, medico_id, fecha, hora, estado) VALUES (?, ?, ?, ?, ?)";

        try(Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,cita.getPaciente().getId());
            ps.setInt(2,cita.getMedico().getId());
            ps.setDate(3,java.sql.Date.valueOf(cita.getFecha()));
            ps.setTime(4,java.sql.Time.valueOf(cita.getHora()));
            ps.setString(5,cita.getEstado());


            int filas = ps.executeUpdate();

            return filas > 0;
        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizarCita(Cita cita){
        String sql = "UPDATE medicos SET paciente_id = ?, medico_id = ?, fecha = ?, hora = ?, estado = ? WHERE id = ?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,cita.getPaciente().getId());
            ps.setInt(2,cita.getMedico().getId());
            ps.setDate(3,java.sql.Date.valueOf(cita.getFecha()));
            ps.setTime(4,java.sql.Time.valueOf(cita.getHora()));
            ps.setString(5,cita.getEstado());
            ps.setInt(6,cita.getId());

            int filas = ps.executeUpdate();

            return  filas > 0;

        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    public LinkedList<Cita> obtenerCitas(){
        LinkedList<Cita> citas = new LinkedList<>();

        String sql = """
        SELECT
            c.id AS cita_id,
            c.fecha,
            c.hora,
            c.estado,
            p.id AS paciente_id,
            p.nombre AS paciente_nombre,
            m.id AS medico_id,
            m.nombre AS medico_nombre,
            m.especialidad
        FROM citas c
        JOIN pacientes p ON c.paciente_id = p.id
        JOIN medicos m ON c.medico_id = m.id
        WHERE c.estado = 'Pendiente'
        ORDER BY c.fecha, c.hora;
    """;

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){

            while (rs.next()) {
                Paciente paciente = new Paciente(
                        rs.getInt("paciente_id"),
                        rs.getString("paciente_nombre")
                );

                Medico medico = new Medico(
                        rs.getInt("medico_id"),
                        rs.getString("medico_nombre"),
                        rs.getString("especialidad")
                );

                Cita cita = new Cita(
                        rs.getInt("cita_id"),
                        paciente,
                        medico,
                        rs.getDate("fecha").toLocalDate(),
                        rs.getTime("hora").toLocalTime(),
                        rs.getString("estado")
                );

                citas.add(cita);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        return citas;
    }

    public boolean eliminarCita(int id){
        String sql = "DELETE FROM citas WHERE id = ?";

        try(Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,id);

            return ps.executeUpdate() > 0;
        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean existenCitaPaciente(int id_paciente){
        String sql = "SELECT 1 FROM citas WHERE paciente_id = ? AND estado = 'Pendiente' LIMIT 1";

        try(Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,id_paciente);

            ResultSet rs = ps.executeQuery();

            return rs.next();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public boolean existenCitaMedico(int id_medico){
        String sql = "SELECT 1 FROM citas WHERE medico_id = ? AND estado = 'Pendiente' LIMIT 1";

        try(Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,id_medico);

            ResultSet rs = ps.executeQuery();

            return rs.next();
        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean marcarCitaAtendida(int id){
        String sql = "UPDATE citas SET estado = ? WHERE id = ?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,"Atendida");
            ps.setInt(2,id);

            int filas = ps.executeUpdate();

            return  filas > 0;

        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean cancelarCita(int id){
        String sql = "UPDATE citas SET estado = ? WHERE id = ?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,"Cancelada");
            ps.setInt(2,id);

            int filas = ps.executeUpdate();

            return  filas > 0;

        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    public Stack<Cita> obtenerHistorial(){
        Stack<Cita> citas = new Stack<>();

        String sql = """
        SELECT
            c.id AS cita_id,
            c.fecha,
            c.hora,
            c.estado,
            p.id AS paciente_id,
            p.nombre AS paciente_nombre,
            m.id AS medico_id,
            m.nombre AS medico_nombre,
            m.especialidad
        FROM citas c
        JOIN pacientes p ON c.paciente_id = p.id
        JOIN medicos m ON c.medico_id = m.id
        WHERE c.estado = 'Atendida' OR c.estado = 'Cancelada'
        ORDER BY c.fecha , c.hora;
    """;

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){

            while (rs.next()) {
                Paciente paciente = new Paciente(
                        rs.getInt("paciente_id"),
                        rs.getString("paciente_nombre")
                );

                Medico medico = new Medico(
                        rs.getInt("medico_id"),
                        rs.getString("medico_nombre"),
                        rs.getString("especialidad")
                );

                Cita cita = new Cita(
                        rs.getInt("cita_id"),
                        paciente,
                        medico,
                        rs.getDate("fecha").toLocalDate(),
                        rs.getTime("hora").toLocalTime(),
                        rs.getString("estado")
                );

                citas.push(cita);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        return citas;
    }


    public boolean comprobarCitaMedico(int id_medico, LocalDate fecha_cita, LocalTime hora_cita){

        String sql = """
               SELECT 1
               FROM citas
               WHERE medico_id = ?
               AND fecha = ?
               AND hora = ?
               AND estado = 'Pendiente'
               LIMIT 1
                """;

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,id_medico);
            ps.setDate(2, Date.valueOf(fecha_cita));
            ps.setTime(3,Time.valueOf(hora_cita));

            ResultSet rs = ps.executeQuery();

            return rs.next();

        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }

    }

    public boolean comprobarCitaPaciente(int id_paciente, LocalDate fecha_cita, LocalTime hora_cita){

        String sql = """
               SELECT 1
               FROM citas
               WHERE paciente_id = ?
               AND fecha = ?
               AND hora = ?
               AND estado = 'Pendiente'
               LIMIT 1
                """;

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,id_paciente);
            ps.setDate(2, Date.valueOf(fecha_cita));
            ps.setTime(3,Time.valueOf(hora_cita));

            ResultSet rs = ps.executeQuery();

            return rs.next();

        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }

    }

}
