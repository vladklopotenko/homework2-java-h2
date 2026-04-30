package org.example.service;

import org.example.config.Database;
import org.example.model.ClientProject;
import org.example.model.LongestProject;
import org.example.model.MaxProjectCountClient;
import org.example.model.MaxSalaryWorker;
import org.example.model.ProjectPrice;
import org.example.model.Worker;
import org.example.model.YoungestEldestWorker;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DatabaseQueryService {
    public static void main(String[] args) {
        DatabaseQueryService service = new DatabaseQueryService();

        System.out.println("Max project count clients:");
        service.findMaxProjectsClient().forEach(System.out::println);

        System.out.println("\nMax salary workers:");
        service.findMaxSalaryWorker().forEach(System.out::println);

        System.out.println("\nLongest projects:");
        service.findLongestProject().forEach(System.out::println);

        System.out.println("\nYoungest and eldest workers:");
        service.findYoungestEldestWorkers().forEach(System.out::println);

        System.out.println("\nProject prices:");
        service.printProjectPrices().forEach(System.out::println);

        System.out.println("\nSenior workers by PreparedStatement parameter:");
        service.findWorkersByLevel("Senior").forEach(System.out::println);

        System.out.println("\nProjects by client name using PreparedStatement parameter:");
        service.findProjectsByClientName("TechNova").forEach(System.out::println);
    }

    public List<MaxProjectCountClient> findMaxProjectsClient() {
        String sql = SqlFileReader.read("find_max_projects_client.sql");
        return executeQuery(sql, resultSet -> new MaxProjectCountClient(
                resultSet.getString("name"),
                resultSet.getInt("project_count")
        ));
    }

    public List<MaxSalaryWorker> findMaxSalaryWorker() {
        String sql = SqlFileReader.read("find_max_salary_worker.sql");
        return executeQuery(sql, resultSet -> new MaxSalaryWorker(
                resultSet.getString("name"),
                resultSet.getInt("salary")
        ));
    }

    public List<LongestProject> findLongestProject() {
        String sql = SqlFileReader.read("find_longest_project.sql");
        return executeQuery(sql, resultSet -> new LongestProject(
                resultSet.getLong("project_id"),
                resultSet.getInt("month_count")
        ));
    }

    public List<YoungestEldestWorker> findYoungestEldestWorkers() {
        String sql = SqlFileReader.read("find_youngest_eldest_workers.sql");
        return executeQuery(sql, resultSet -> new YoungestEldestWorker(
                resultSet.getString("type"),
                resultSet.getString("name"),
                resultSet.getDate("birthday").toLocalDate()
        ));
    }

    public List<ProjectPrice> printProjectPrices() {
        String sql = SqlFileReader.read("print_project_prices.sql");
        return executeQuery(sql, resultSet -> new ProjectPrice(
                resultSet.getLong("project_id"),
                resultSet.getLong("price")
        ));
    }

    public List<Worker> findWorkersByLevel(String level) {
        String sql = SqlFileReader.read("find_workers_by_level.sql");
        return executePreparedQuery(sql, statement -> statement.setString(1, level), resultSet -> new Worker(
                resultSet.getString("name"),
                resultSet.getDate("birthday").toLocalDate(),
                resultSet.getString("level"),
                resultSet.getInt("salary")
        ));
    }

    public List<ClientProject> findProjectsByClientName(String clientName) {
        String sql = SqlFileReader.read("find_projects_by_client_name.sql");
        return executePreparedQuery(sql, statement -> statement.setString(1, clientName), resultSet -> new ClientProject(
                resultSet.getLong("project_id"),
                resultSet.getString("client_name"),
                resultSet.getDate("start_date").toLocalDate(),
                resultSet.getDate("finish_date").toLocalDate(),
                resultSet.getInt("month_count")
        ));
    }

    private <T> List<T> executeQuery(String sql, ResultSetMapper<T> mapper) {
        return executePreparedQuery(sql, statement -> { }, mapper);
    }

    private <T> List<T> executePreparedQuery(String sql, StatementBinder binder, ResultSetMapper<T> mapper) {
        List<T> result = new ArrayList<>();
        try (Connection connection = Database.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            binder.bind(statement);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    result.add(mapper.map(resultSet));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Can not execute query", e);
        }
        return result;
    }

    @FunctionalInterface
    private interface ResultSetMapper<T> {
        T map(ResultSet resultSet) throws SQLException;
    }

    @FunctionalInterface
    private interface StatementBinder {
        void bind(PreparedStatement statement) throws SQLException;
    }
}
