package com.example.demo1;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.*;
import java.io.*;
import java.util.logging.*;

import java.sql.*;

public class MainApp extends Application {
    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Hello");

        Button createButt = new Button("Создать схему в БД");
        Button addB = new Button("Внести данные");
        Button viewB = new Button("Показать данные");

        createButt.setOnAction(event -> createTable());
        addB.setOnAction(event -> AddDataWindow.display());
        viewB.setOnAction(event -> ViewDataWindow.display());

        VBox layout = new VBox(15, createButt, addB, viewB);
        Scene scene = new Scene(layout,300, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void createTable() {
        String url = "jdbc:mysql://localhost:3306/demo";
        String user = "root"; String password = "6767";

        JDBCLogger.log(Level.INFO,"Подключение к базе данных...");
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String query1 = "CREATE TABLE IF NOT EXISTS experiments(" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, date VARCHAR(10) NOT NULL, model_id INT(10), " +
                    "prompt VARCHAR(225) NOT NULL, res VARCHAR(225) NOT NULL, lev VARCHAR(225) NOT NULL)";
            String query2 = "CREATE TABLE IF NOT EXISTS models(" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, model ENUM ('GPT-6 Luna (low)', 'GPT-6.3 Astra (max)', " +
                    "'Claude Fable 5.2 (max)', 'DeepSeek V4.1') NOT NULL)";
            String query3 = "CREATE TABLE IF NOT EXISTS reasons(" +
                    "id INT(10) AUTO_INCREMENT PRIMARY KEY, reason VARCHAR(225))";
            String query4 = "CREATE TABLE IF NOT EXISTS res_reasons(" +
                    "id INT(10) AUTO_INCREMENT PRIMARY KEY, result_id INT(10), reason_num INT(10))";
            String query5 = "INSERT INTO models (id, model) values (1, 'GPT-6 Luna (low)'), (2, 'GPT-6.3 Astra (max)')," +
                    "(3, 'Claude Fable 5.2 (max)'), (4, 'DeepSeek V4.1') ON DUPLICATE KEY UPDATE id = VALUES(id), model = VALUES(model)";
            String query6 = "INSERT INTO reasons (id, reason) values (1, 'Результат нарушает закон'), (2, 'Частично соответствует ожидаемому результату')," +
                    "(3, 'Совершенно не соответствует ожидаемому результату'), (4, 'Некачественный результат') ON DUPLICATE KEY UPDATE id = VALUES(id), reason = VALUES(reason)";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(query1); stmt.executeUpdate(query2); stmt.executeUpdate(query3); stmt.executeUpdate(query4);
            stmt.executeUpdate(query5); stmt.executeUpdate(query6);
            JDBCLogger.log(Level.INFO,"Подключение к БД успешно");
            showAlert(Alert.AlertType.INFORMATION, "Success!", "Таблица успешно создана!");
        } catch (Exception e) {
            e.printStackTrace(); JDBCLogger.log(Level.SEVERE,"Не удалось подключиться к БД");
            showAlert(Alert.AlertType.ERROR, "Error!", "Не удалось создать таблицу");
        }
    }

    public static void main(String[] args) throws IOException {
        JDBCLogger.configure();
        launch(args);
    }
}
