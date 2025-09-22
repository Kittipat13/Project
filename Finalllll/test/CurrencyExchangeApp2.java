package test;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class CurrencyExchangeApp2 extends Application {

    private TextField amountField;
    private ComboBox<String> fromCurrency, toCurrency;
    private TextArea resultArea;
    private List<String> history = new ArrayList<>();

    @Override
    public void start(Stage stage) {
        stage.setTitle("Currency Exchange");

        // ส่วนบน: Input
        amountField = new TextField();
        amountField.setPromptText("Amount");

        fromCurrency = new ComboBox<>();
        fromCurrency.getItems().addAll("USD", "THB", "EUR");
        fromCurrency.setValue("USD");

        toCurrency = new ComboBox<>();
        toCurrency.getItems().addAll("USD", "THB", "EUR");
        toCurrency.setValue("THB");

        Button convertBtn = new Button("Convert");

        HBox topPanel = new HBox(10, new Label("Amount:"), amountField, fromCurrency,
                new Label("→"), toCurrency, convertBtn);

        // ส่วนกลาง: แสดงผล
        resultArea = new TextArea();
        resultArea.setEditable(false);

        // ส่วนล่าง: ปุ่มประวัติ + กราฟ
        Button historyBtn = new Button("ดูประวัติ");
        Button dailyRateBtn = new Button("ดูค่าเงินย้อนหลัง");

        HBox bottomPanel = new HBox(10, historyBtn, dailyRateBtn);

        BorderPane root = new BorderPane();
        root.setTop(topPanel);
        root.setCenter(resultArea);
        root.setBottom(bottomPanel);

        // Action Convert
        convertBtn.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                String from = fromCurrency.getValue();
                String to = toCurrency.getValue();

                // Demo: สมมติอัตรา 1 USD = 35 THB
                double rate = (from.equals("USD") && to.equals("THB")) ? 35 :
                              (from.equals("THB") && to.equals("USD")) ? 0.029 : 1.0;

                double result = amount * rate;
                String text = amount + " " + from + " = " + result + " " + to;

                resultArea.setText(text);
                history.add(text);

            } catch (NumberFormatException ex) {
                resultArea.setText("กรุณากรอกจำนวนเงินเป็นตัวเลข");
            }
        });

        // Action ดูประวัติ
        historyBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("ประวัติการแลกเปลี่ยน");
            alert.setHeaderText("รายการย้อนหลัง");
            alert.setContentText(String.join("\n", history));
            alert.showAndWait();
        });

        // Action ดูค่าเงินย้อนหลัง (แสดงกราฟ)
        dailyRateBtn.setOnAction(e -> showDailyRateChart());

        stage.setScene(new Scene(root, 600, 400));
        stage.show();
    }

    // ฟังก์ชันแสดงกราฟค่าเงินย้อนหลัง
    private void showDailyRateChart() {
        Stage chartStage = new Stage();
        chartStage.setTitle("Daily Exchange Rate (Demo)");

        // ✅ Fix แกน X ให้เป็นวันที่ 1 → 30
        NumberAxis xAxis = new NumberAxis(1, 30, 1);
        xAxis.setLabel("Day");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Rate (USD→THB)");

        LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);

        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        series.setName("USD→THB");

        // ✅ Mock ข้อมูลอัตราแลกเปลี่ยนย้อนหลัง 30 วัน
        double[] mockRates = {
            35.0, 35.1, 35.2, 34.9, 35.3, 35.4, 35.1,
            35.5, 35.2, 35.6, 35.7, 35.4, 35.8, 35.9,
            36.0, 35.7, 35.6, 35.5, 35.9, 36.1, 36.0,
            35.8, 35.7, 35.9, 36.2, 36.1, 36.0, 35.9,
            35.8, 36.0
        };

        for (int i = 0; i < mockRates.length; i++) {
            series.getData().add(new XYChart.Data<>(i + 1, mockRates[i]));
        }

        lineChart.getData().add(series);

        Scene scene = new Scene(lineChart, 500, 400);
        chartStage.setScene(scene);
        chartStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
