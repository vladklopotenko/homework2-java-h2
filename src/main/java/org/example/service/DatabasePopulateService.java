package org.example.service;

import org.example.config.Database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabasePopulateService {
    public static void main(String[] args) {
        new DatabasePopulateService().populate();
        System.out.println("Database has been populated successfully.");
    }

    public void populate() {
        String sql = SqlFileReader.read("populate_db.sql");
        try (Connection connection = Database.getInstance().getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException e) {
            throw new IllegalStateException("Can not populate database", e);
        }
    }
}
