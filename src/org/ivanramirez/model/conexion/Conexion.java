
package org.ivanramirez.model.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/mecanica_in4cm?serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASSWORD = "Nehemias2009";

    public static Connection conectar() {

        Connection conexion = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conexion = DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException e) {

            System.err.println("No driver JDBC");

        } catch (SQLException e) {

            System.err.println("Error conexión: " + e.getMessage());

        }

        return conexion;
    }
}
