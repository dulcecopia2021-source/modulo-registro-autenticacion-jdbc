package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

   private static final String URL =
"jdbc:mysql://127.0.0.1:3306/plataforma_recetas_saludables";

    private static final String USUARIO = "root";

    private static final String PASSWORD = "root";

    public static Connection conectar() {

        Connection conexion = null;

        try {

            conexion = DriverManager.getConnection(
                    URL,
                    USUARIO,
                    PASSWORD
            );

            System.out.println("Conexión exitosa a MySQL");

        } catch (SQLException e) {

            System.out.println("Error de conexión: " + e.getMessage());

        }

        return conexion;
    }
}