package main;

import java.sql.Connection;

public class Main {

    public static void main(String[] args) {

        Conexion con = new Conexion();
        Connection conexion = con.getConnection();

        if (conexion != null) {
            System.out.println("Conexión exitosa");
        } else {
            System.out.println("Error de conexión");
        }

    }
}