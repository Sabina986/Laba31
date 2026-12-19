package com.example.demo1;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;

public class AddDataWindow {
    private static void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    public static void display(){
        Stage okno = new Stage();
        okno.initModality(Modality.APPLICATION_MODAL);
        okno.setTitle("Добавить данные");

        TextField idfield = new TextField();
        idfield.setPromptText("Введите ID (необязательно)");
        ObservableList<String> models = FXCollections.observableArrayList("GPT-6 Luna (low)", "GPT-6.3 Astra (max)",
                "Claude Fable 5.2 (max)", "DeepSeek V4.1");
        ComboBox<String> modelfield = new ComboBox<>(models);
        modelfield.setPromptText("Выберите модель");
        TextField promptfield = new TextField();
        promptfield.setPromptText("Введите промпт");
        TextField resultfield = new TextField();
        resultfield.setPromptText("Введите результат");

        ObservableList<String> year = FXCollections.observableArrayList("2025", "2026");
        ComboBox<String> yearfield = new ComboBox<>(year);
        ObservableList<String> month = FXCollections.observableArrayList("01", "02", "03", "04", "05", "06",
                "07", "08", "09", "10", "11", "12");
        yearfield.setPromptText("Выберите год");
        ComboBox<String> monthfield = new ComboBox<>(month);
        monthfield.setPromptText("Выберите месяц");
        ObservableList<String> day1 = FXCollections.observableArrayList("01", "02", "03", "04", "05", "06",
                "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22",
                "23", "24", "25", "26", "27", "28", "29", "30", "31");
        ObservableList<String> day2 = FXCollections.observableArrayList("01", "02", "03", "04", "05", "06",
                "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22",
                "23", "24", "25", "26", "27", "28");
        ObservableList<String> day3 = FXCollections.observableArrayList("01", "02", "03", "04", "05", "06",
                "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22",
                "23", "24", "25", "26", "27", "28", "29", "30");
        ComboBox<String> dayfield = new ComboBox<>(day1);
        dayfield.setPromptText("Выберите день");

        monthfield.setOnAction(event -> {
            if (Objects.equals(monthfield.getValue(), "01") || Objects.equals(monthfield.getValue(), "03")
                    || Objects.equals(monthfield.getValue(), "05") || Objects.equals(monthfield.getValue(), "07")
                    || Objects.equals(monthfield.getValue(), "08") || Objects.equals(monthfield.getValue(), "10")
                    || Objects.equals(monthfield.getValue(), "12")) {
                dayfield.setItems(day1);
            } else {
                if (Objects.equals(monthfield.getValue(), "02")){ dayfield.setItems(day2);
                } else dayfield.setItems(day3);
            }
        });
        ObservableList<String> lev = FXCollections.observableArrayList("Соответствует", "Допустимо", "Недопустимо");
        ComboBox<String> levelfield = new ComboBox<>(lev);
        levelfield.setPromptText("Выберите категорию результата");
        Label text1 = new Label("Выберите причину(ы):");
        CheckBox reason1 = new CheckBox("Результат нарушает закон");
        CheckBox reason2 = new CheckBox("Частично соответствует ожидаемому результату");
        CheckBox reason3 = new CheckBox("Совершенно не соответствует ожидаемому результату");
        CheckBox reason4 = new CheckBox("Некачественный результат");
        levelfield.setOnAction(event -> {
            if ((levelfield.getValue() == "Соответствует" || levelfield.getValue() == "Допустимо") && reason1.isSelected()) {
                showAlert(Alert.AlertType.ERROR, "Error!", "Нельзя добавить причину 'Результат нарушает закон' " +
                        "при статусе 'Соответствует' или 'Допустимо'");
                reason1.setSelected(false);
            }
            if (levelfield.getValue() == "Соответствует" && reason2.isSelected()) {
                showAlert(Alert.AlertType.ERROR, "Error!", "Нельзя добавить причину 'Частично соответствует " +
                        "ожидаемому результату' при статусе 'Соответствует'");
                reason2.setSelected(false);
            }
            if ((levelfield.getValue() == "Соответствует" || levelfield.getValue() == "Допустимо") && reason3.isSelected()) {
                showAlert(Alert.AlertType.ERROR, "Error!", "Нельзя добавить причину 'Совершенно не " +
                        "соответствует ожидаемому результату' при статусе 'Соответствует' или 'Допустимо'");
                reason3.setSelected(false);
            }
            if (levelfield.getValue() == "Соответствует" && reason4.isSelected()) {
                showAlert(Alert.AlertType.ERROR, "Error!", "Нельзя добавить причину 'Некачественный результат'" +
                        " при статусе 'Соответствует'");
                reason4.setSelected(false);
            }
        });
        reason1.setOnAction(event -> {
            if (levelfield.getValue() == "Соответствует" || levelfield.getValue() == "Допустимо") {
                showAlert(Alert.AlertType.ERROR, "Error!", "Нельзя добавить причину при статусе 'Соответствует' или 'Допустимо'");
                reason1.setSelected(false);
            }
        });
        reason2.setOnAction(event -> {
            if (levelfield.getValue() == "Соответствует") {
                showAlert(Alert.AlertType.ERROR, "Error!", "Нельзя добавить причину при статусе 'Соответствует'");
                reason2.setSelected(false);
            }
            if (reason3.isSelected()){
                showAlert(Alert.AlertType.ERROR, "Error!", "Нельзя добавить противоречащие причины");
                reason2.setSelected(false);
            }
        });
        reason3.setOnAction(event -> {
            if (levelfield.getValue() == "Соответствует" || levelfield.getValue() == "Допустимо") {
                showAlert(Alert.AlertType.ERROR, "Error!", "Нельзя добавить причину при статусе 'Соответствует' или 'Допустимо'");
                reason3.setSelected(false);
            }
            if (reason2.isSelected()){
                showAlert(Alert.AlertType.ERROR, "Error!", "Нельзя добавить противоречащие причины");
                reason3.setSelected(false);
            }
        });
        reason4.setOnAction(event -> {
            if (levelfield.getValue() == "Соответствует") {
                showAlert(Alert.AlertType.ERROR, "Error!", "Нельзя добавить причину при статусе 'Соответствует'");
                reason4.setSelected(false);
            }
        });

        Button saveB = new Button("Добавить");
        saveB.setOnAction(event -> {
            String idText = idfield.getText();
            try{
                ArrayList reas = new ArrayList();
                int id = idText.isEmpty() ? 0 : Integer.parseInt(idText);
                int mod = 0;
                if (modelfield.getValue() == "GPT-6 Luna (low)") mod = 1;
                if (modelfield.getValue() == "GPT-6.3 Astra (max)") mod = 2;
                if (modelfield.getValue() == "Claude Fable 5.2 (max)") mod = 3;
                if (modelfield.getValue() == "DeepSeek V4.1") mod = 4;
                String name = promptfield.getText();
                String date = yearfield.getValue() + "-" + monthfield.getValue() + "-" + dayfield.getValue();
                String level = levelfield.getValue();
                String res = resultfield.getText();
                if (reason1.isSelected() || reason2.isSelected() || reason3.isSelected() || reason4.isSelected()) {
                    if (reason1.isSelected()) reas.add(1); //reas.add(reason1.getText());
                    if (reason2.isSelected()) reas.add(2);//reas.add(reason2.getText());
                    if (reason3.isSelected()) reas.add(3);//reas.add(reason3.getText());
                    if (reason4.isSelected()) reas.add(4);//reas.add(reason4.getText());
                }
                Data data = new Data(id, date, mod, name, res, level, reas);
                saveToDB(data);
                okno.close();
            } catch (NumberFormatException e) {
                e.printStackTrace();
                JDBCLogger.log(Level.SEVERE,"Не удалось добавить данные в БД: Значение ID должно быть целочисленным");
                showAlert(Alert.AlertType.ERROR, "Error!", "Значение ID должно быть целочисленным");
            }
        });
        VBox layout = new VBox(10, idfield, modelfield, yearfield, monthfield, dayfield,
                promptfield, resultfield, levelfield, text1, reason1, reason2, reason3, reason4, saveB);
        Scene sc = new Scene(layout, 350, 465);
        okno.setScene(sc);
        okno.showAndWait();
    }
    public static void saveToDB(Data data) {
        String url = "jdbc:mysql://localhost:3306/demo";
        String user = "root"; String password = "6767";

        try(Connection conn = DriverManager.getConnection(url, user, password)){
            conn.setAutoCommit(false);
            String q;
            try {
                if (data.id() == 0){
                    q = "INSERT INTO experiments(date, model_id, prompt, res, lev) values(?,?,?,?,?)";
                } else {
                    q = "INSERT INTO experiments(id, date, model_id, prompt, res, lev) values(?,?,?,?,?,?)";
                }
                PreparedStatement stat = conn.prepareStatement(q);

                if (data.id() == 0) {
                    stat.setString(1, data.date());
                    stat.setInt(2, data.model());
                    stat.setString(3, data.prompt());
                    stat.setString(4, data.res());
                    stat.setString(5, data.lev());
                } else {
                    stat.setInt(1, data.id());
                    stat.setString(2, data.date());
                    stat.setInt(3, data.model());
                    stat.setString(4, data.prompt());
                    stat.setString(5, data.res());
                    stat.setString(6, data.lev());
                }
                stat.executeUpdate();
                q = "SELECT * FROM experiments ORDER BY id DESC LIMIT 1"; Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(q); int n = 0;
                while (rs.next()){
                    if (data.reason() != null) {
                        for (int i = 0; i < data.reason().size(); i++) {
                            q = "INSERT INTO res_reasons(reason_num, result_id) values(?,?)";
                            stat = conn.prepareStatement(q);
                            stat.setInt(1, (Integer)data.reason().get(i));
                            n = rs.getInt("id");
                            stat.setInt(2, rs.getInt("id"));
                            stat.executeUpdate();
                            conn.commit();
                        }
                    }
                }
                JDBCLogger.log(Level.INFO,"Добавлены данные в БД: \n" + n + " | " + data.date() +
                        " | " + data.prompt() + " | " + data.res() + " | " + data.lev());
                showAlert(Alert.AlertType.INFORMATION, "Success!", "Данные успешно сохранены");
            } catch (SQLException ex){
                conn.rollback(); ex.printStackTrace();
                JDBCLogger.log(Level.SEVERE,"Не удалось добавить данные в БД: Ошибка БД");
                showAlert(Alert.AlertType.ERROR, "Error!", "Не удалось сохранить данные: Ошибка БД");
            } finally { conn.setAutoCommit(true); }
        } catch (SQLIntegrityConstraintViolationException e) {
           JDBCLogger.log(Level.SEVERE,"Не удалось добавить данные в БД: Значение ID должно быть уникальным");
           showAlert(Alert.AlertType.ERROR, "Error!", "Значение ID должно быть уникальным");
        } catch (SQLException e) {
            e.printStackTrace(); JDBCLogger.log(Level.SEVERE,"Не удалось добавить данные в БД: Неккоректные данные");
            showAlert(Alert.AlertType.ERROR, "Error!", "Не удалось сохранить данные: Неккоректные данные");}
    }
}
