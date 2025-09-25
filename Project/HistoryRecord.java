import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HistoryRecord {
    private String fromCurrency;
    private String toCurrency;
    private double amount;
    private double result;
    private LocalDateTime timestamp;

    public HistoryRecord(String fromCurrency, String toCurrency, double amount, double result) {
        this.fromCurrency = fromCurrency;
        this.toCurrency = toCurrency;
        this.amount = amount;
        this.result = result;
        this.timestamp = LocalDateTime.now(); // ใช้เวลาปัจจุบัน
    }

    public String getFromCurrency() {
        return fromCurrency;
    }

    public String getToCurrency() {
        return toCurrency;
    }

    public double getAmount() {
        return amount;
    }

    public double getResult() {
        return result;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // ใช้สำหรับแสดงผล
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "[" + timestamp.format(formatter) + "] " +
               String.format("%.2f %s → %.2f %s", amount, fromCurrency, result, toCurrency);
    }

    // ใช้สำหรับบันทึกไฟล์ CSV
    public String toCSV() {
        return String.format("%s,%s,%.2f,%.2f,%s", fromCurrency, toCurrency, amount, result, timestamp.toString());
    }

    public static HistoryRecord fromCSV(String line) {
        String[] parts = line.split(",");
        if (parts.length != 5) return null;

        String from = parts[0];
        String to = parts[1];
        double amount = Double.parseDouble(parts[2]);
        double result = Double.parseDouble(parts[3]);
        LocalDateTime time = LocalDateTime.parse(parts[4]);

        HistoryRecord record = new HistoryRecord(from, to, amount, result);
        record.timestamp = time;
        return record;
    }
}
