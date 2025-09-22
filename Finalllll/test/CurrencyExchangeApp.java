package test;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class CurrencyExchangeApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Currency Exchange");

        // ปุ่ม
        Button historyBtn = new Button("ดูประวัติ");
        Button dailyRateBtn = new Button("ดูค่าเงินย้อนหลัง");

        // แถบล่าง
        HBox bottomPanel = new HBox(10, historyBtn, dailyRateBtn);

        BorderPane root = new BorderPane();
        root.setBottom(bottomPanel);

        // Action ปุ่มดูค่าเงินย้อนหลัง
        dailyRateBtn.setOnAction(e -> showDailyRateChart());

        Scene scene = new Scene(root, 600, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // ฟังก์ชันแสดงกราฟย้อนหลัง
    private void showDailyRateChart() {
        Stage chartStage = new Stage();
        chartStage.setTitle("Daily Exchange Rate");

        NumberAxis xAxis = new NumberAxis(1, 30, 1);
        xAxis.setLabel("Day");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Rate");

        LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);

        // ComboBox เลือกคู่เงิน (อยู่ในหน้ากราฟ)
        ComboBox<String> pairBox = new ComboBox<>();
        pairBox.getItems().addAll("USD→THB", "THB→USD", "USD→EUR", "EUR→THB");
        pairBox.setValue("USD→THB");

        // โหลดข้อมูลครั้งแรก
        updateChart(lineChart, pairBox.getValue());

        // เวลาเปลี่ยนค่า -> อัปเดตกกราฟ
        pairBox.setOnAction(e -> {
            lineChart.getData().clear();
            updateChart(lineChart, pairBox.getValue());
        });

        BorderPane chartRoot = new BorderPane();
        chartRoot.setTop(pairBox);
        chartRoot.setCenter(lineChart);

        Scene scene = new Scene(chartRoot, 600, 400);
        chartStage.setScene(scene);
        chartStage.show();
    }

    // ฟังก์ชันอัปเดตข้อมูลกราฟ
    private void updateChart(LineChart<Number, Number> lineChart, String pair) {
        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        series.setName(pair);

        // mock data 30 วัน (คุณสามารถเปลี่ยนเป็น API จริงได้)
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
    }

    public static void main(String[] args) {
        launch(args);
    }
}
