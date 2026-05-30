package main;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class Conexion {

    // Nuestro tiene el usuario de root
    private static String User = "root";

    // Variable que almacena la contraseña del usuario de MySQL
    private static String Password = "123456789";

    // Variable que almacena la URI de conexión a la base de datos
    // jdbc:mysql:// indica que se usará MySQL
    // localhost indica que MySQL está en la misma computadora
    // 3306 es el puerto por defecto de MySQL
    // ejemplo1 es el nombre de la base de datos
    private static String Url = "jdbc:mysql://localhost:3306/ejemplo1";

    /*
     * Método público llamado getConnection
     * Devuelve un objeto de tipo Connection
     * Este método intenta conectarse a la base de datos
     */
    public Connection getConnection() {

        // Se declara una variable llamada conx de tipo Connection
        // Se inicia con null porque todavía no existe una conexión
        Connection conx = null;

        try {

            /*
             * DriverManager intenta establecer la conexión con MySQL
             * Se envía tres datos:
             * Url: dirección de la base de datos
             * User: usuario de MySQL
             * Password: contraseña configurada
             */
            conx = (Connection) DriverManager.getConnection(Url, User, Password);

            // Si la conexión fue exitosa
            System.out.println("Conexión Establecida");

        } catch (SQLException e) {

            // Muestra un mensaje indicando si hubo un error en la conexión
            System.out.println("Error en la conexión");
        }

        // Devuelve la conexión si fue exitosa
        // Si hubo algún error, devuelve null
        return conx;
    }
}