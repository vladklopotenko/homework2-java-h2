package org.example.service;

import org.example.config.Database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitService {
    public static void main(String[] args) {
        new DatabaseInitService().init();
        System.out.println("Database structure has been created successfully.");
    }

    public void init() {
        executeScript("init_db.sql");
    }

    private void executeScript(String fileName) {
        String sql = SqlFileReader.read(fileName);
        try (Connection connection = Database.getInstance().getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException e) {
            throw new IllegalStateException("Can not initialize database", e);
        }
    }
}
