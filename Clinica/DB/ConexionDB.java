package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {


    private static final String URL = "jdbc:postgresql://localhost:5432/Clinica";
    private static final String USUARIO = "postgres";
    private static final String CONTRASENA = "edmagi16";

    private static Connection conexion = null;


    private ConexionDB() {
    }

    public static Connection getConexion() throws SQLException{
        Connection conn = DriverManager.getConnection(URL,USUARIO,CONTRASENA);
        System.out.println("Conexion a al base de datos establecida exitosamente");
        return conn;
    }


}