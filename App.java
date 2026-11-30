package ru.guu;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label firstLabel = new Label("Введите первое число:");
        TextField firstField = new TextField();
        firstField.setPromptText("Например, 2");

        Label secondLabel = new Label("Введите второе число:");
        TextField secondField = new TextField();
        secondField.setPromptText("Например, 3");

        Button calculateButton = new Button("Посчитать сумму");
        Button clearButton = new Button("Очистить");
        Label resultLabel = new Label("Сумма:");
        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");

        calculateButton.setOnAction(event -> {
            errorLabel.setText("");
            resultLabel.setText("Сумма:");

            try {
                String firstText = firstField.getText().trim();
                String secondText = secondField.getText().trim();

                if (firstText.isEmpty() || secondText.isEmpty()) {
                    throw new IllegalArgumentException("Заполните оба поля.");
                }

                double firstNumber = Double.parseDouble(firstText);
                double secondNumber = Double.parseDouble(secondText);

                if (!Double.isFinite(firstNumber) || !Double.isFinite(secondNumber)) {
                    throw new IllegalArgumentException("Введите конечные числовые значения.");
                }

                double sum = firstNumber + secondNumber;
                if (!Double.isFinite(sum)) {
                    throw new IllegalArgumentException("Результат слишком велик.");
                }
                resultLabel.setText("Сумма: " + sum);
            } catch (NumberFormatException ex) {
                errorLabel.setText("Ошибка: введите числа, используя точку для дробной части.");
            } catch (IllegalArgumentException ex) {
                errorLabel.setText("Ошибка: " + ex.getMessage());
            }
        });

        clearButton.setOnAction(event -> {
            firstField.clear();
            secondField.clear();
            resultLabel.setText("Сумма:");
            errorLabel.setText("");
            firstField.requestFocus();
        });

        VBox root = new VBox(10,
                firstLabel, firstField,
                secondLabel, secondField,
                calculateButton, clearButton,
                resultLabel, errorLabel);
        root.setPadding(new Insets(16));
        root.setPrefWidth(360);

        Scene scene = new Scene(root, 380, 330);
        primaryStage.setTitle("Калькулятор суммы");
        primaryStage.setScene(scene);
        primaryStage.show();
        firstField.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
