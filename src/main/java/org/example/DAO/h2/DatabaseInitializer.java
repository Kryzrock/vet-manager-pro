package org.example.DAO.h2;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.stream.Collectors;

public class DatabaseInitializer {
    private static final String URL = "jdbc:h2:./data/test";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static void initialize() {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement statement = connection.createStatement();
             InputStream inputStream = DatabaseInitializer.class.getClassLoader().getResourceAsStream("schema.sql")) {

            if (inputStream == null) {
                System.err.println("No se pudo encontrar el archivo schema.sql");
                return;
            }

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
                String sql = reader.lines().collect(Collectors.joining("\n"));
                statement.execute(sql);
                System.out.println("Base de datos inicializada correctamente.");
            }

            // Cargar datos de prueba (seed data) si la base de datos está vacía
            boolean isEmpty = true;
            try (ResultSet rs = statement.executeQuery("SELECT COUNT(*) FROM EmpleadosEncargado")) {
                if (rs.next() && rs.getInt(1) > 0) {
                    isEmpty = false;
                }
            } catch (SQLException e) {
                // Si la tabla no existe por alguna razón
            }

            if (isEmpty) {
                try (InputStream seedStream = DatabaseInitializer.class.getClassLoader().getResourceAsStream("seed-data.sql")) {
                    if (seedStream != null) {
                        try (BufferedReader reader = new BufferedReader(new InputStreamReader(seedStream))) {
                            String seedSql = reader.lines().collect(Collectors.joining("\n"));
                            statement.execute(seedSql);
                            System.out.println("Datos de prueba (seed-data) cargados con éxito.");
                        }
                    } else {
                        System.out.println("No se encontró el archivo seed-data.sql.");
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
