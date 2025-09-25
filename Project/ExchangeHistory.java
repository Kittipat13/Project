import java.util.*;
import java.io.*;

public class ExchangeHistory {
    private List<HistoryRecord> records;

    public ExchangeHistory() {
        this.records = new ArrayList<>();
    }

    public void addRecord(HistoryRecord record) {
        records.add(record);
    }

    public List<HistoryRecord> getAllRecords() {
        return records;
    }

    public void printAll() {
        for (HistoryRecord record : records) {
            System.out.println(record);
        }
    }

    // บันทึกลงไฟล์ CSV
    public void saveToFile(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (HistoryRecord record : records) {
                writer.write(record.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving history: " + e.getMessage());
        }
    }

    // โหลดจากไฟล์ CSV
    public void loadFromFile(String filename) {
        records.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                HistoryRecord record = HistoryRecord.fromCSV(line);
                if (record != null) {
                    records.add(record);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading history: " + e.getMessage());
        }
    }
}
