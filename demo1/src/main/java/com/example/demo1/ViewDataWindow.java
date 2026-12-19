package com.example.demo1;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Level;

public class ViewDataWindow {
    private static void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void display() {
        Stage window = new Stage();
        window.setTitle("Вывести данные");

        TableView<Vyvod> tablv = new TableView<>();

        TableColumn<Vyvod, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue().id()));
        TableColumn<Vyvod, String> dateColumn = new TableColumn<>("Дата");
        dateColumn.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue().date()));
        TableColumn<Vyvod, String> modelColumn = new TableColumn<>("Модель");
        modelColumn.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue().model()));
        TableColumn<Vyvod, String> promptColumn = new TableColumn<>("Промпт");
        promptColumn.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue().prompt()));
        TableColumn<Vyvod, String> resColumn = new TableColumn<>("Результат");
        resColumn.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue().res()));
        TableColumn<Vyvod, String> levColumn = new TableColumn<>("Категория");
        levColumn.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue().lev()));
        TableColumn<Vyvod, ArrayList> reasonsColumn = new TableColumn<>("Причина");
        reasonsColumn.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue().reason()));

        tablv.getSortOrder();
        tablv.getColumns().addAll(idColumn, dateColumn, modelColumn, promptColumn, resColumn, levColumn, reasonsColumn);
        tablv.setItems(fetchData());

        Scene sc = new Scene(tablv, 560, 300);
        window.setScene(sc); window.showAndWait();
    }
    private static ObservableList<Vyvod> fetchData() {
        ObservableList<Vyvod> dt = FXCollections.observableArrayList();
        ArrayList reasonss = new ArrayList();
        String url = "jdbc:mysql://localhost:3306/demo";
        String user = "root"; String password = "6767";

        try(Connection conn = DriverManager.getConnection(url, user, password)){
            String q = "SELECT e.*, m.* FROM experiments e INNER JOIN models m ON e.model_id = m.id ";

            String q1 = "SELECT ex.*, rr.*, r.* FROM experiments ex " +
            "INNER JOIN res_reasons rr ON rr.result_id = ex.id " +
            "LEFT JOIN reasons r ON rr.reason_num = r.id";

            Statement st = conn.createStatement();
            Statement st1 = conn.createStatement();
            ResultSet rs = st.executeQuery(q);
            ResultSet rs1 = st1.executeQuery(q1);

            while (rs.next()) {
                ArrayList reasonss1 = new ArrayList();
                while (rs1.next()) {
                    System.out.print(rs1.getInt("id"));
                    if (rs1.getInt("id") == rs1.getInt("result_id")){
                        reasonss1.add(rs1.getString("reason"));
                    }
                    reasonss = reasonss1;
                }
                dt.add(new Vyvod(rs.getInt("id"),rs.getString("date"), rs.getString("model"),
                        rs.getString("prompt"), rs.getString("res"), rs.getString("lev"), reasonss));
            }
        } catch (Exception e) {
            e.printStackTrace(); JDBCLogger.log(Level.SEVERE, "Не удалось получить данные из БД");
            showAlert(Alert.AlertType.ERROR, "Error!", "Не удалось получить данные из БД");
        }
        return dt;
    }
}
