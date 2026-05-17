package conexion;

import java.io.FileInputStream;
import java.io.IOException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.util.Properties;

public class Conexion {

    private static String URL;

    private static String USER;

    private static String PASSWORD;

    static {

        try {

            Properties properties =
                    new Properties();

            properties.load(
                    new FileInputStream(
                            "config.properties"
                    )
            );

            URL =
                    properties.getProperty(
                            "db.url"
                    );

            USER =
                    properties.getProperty(
                            "db.user"
                    );

            PASSWORD =
                    properties.getProperty(
                            "db.password"
                    );

        } catch (IOException e) {

            System.out.println(
                    "Error cargando configuracion: "
                    + e.getMessage()
            );
        }
    }

    public static Connection getConexion() {

        Connection conexion = null;

        try {

            conexion =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD
                    );

        } catch (SQLException e) {

            System.out.println(
                    "Error de conexion: "
                    + e.getMessage()
            );
        }

        return conexion;
    }
}