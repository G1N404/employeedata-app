package com.employeedata;

import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class DataModel {
    private static final String DATA_FILE = System.getProperty("user.home") + "/.employeedata/employees.csv";
    private static final String[] COLUMNS = {"ID", "First Name", "Last Name", "Email", "Phone", "Department", "Position", "Salary", "Join Date", "Status"};
    
    public static void saveData() {
        try {
            Files.createDirectories(Paths.get(DATA_FILE).getParent());
            try (PrintWriter writer = new PrintWriter(DATA_FILE)) {
                writer.println(String.join(",", COLUMNS));
                DefaultTableModel model = new DefaultTableModel(COLUMNS, 0);
                loadData(model);
                for (int i = 0; i < model.getRowCount(); i++) {
                    StringBuilder row = new StringBuilder();
                    for (int j = 0; j < model.getColumnCount(); j++) {
                        String value = model.getValueAt(i, j) != null ? model.getValueAt(i, j).toString() : "";
                        row.append("\"").append(value.replace("\"", "\"\"")).append("\"");
                        if (j < model.getColumnCount() - 1) row.append(",");
                    }
                    writer.println(row);
                }
            }
        } catch (IOException ignored) {}
    }
    
    public static void loadData(DefaultTableModel model) {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            model.addRow(new Object[]{"1", "John", "Doe", "john@company.com", "555-0101", "Engineering", "Software Engineer", "$85,000", "2023-01-15", "Active"});
            model.addRow(new Object[]{"2", "Jane", "Smith", "jane@company.com", "555-0102", "HR", "HR Manager", "$95,000", "2022-06-20", "Active"});
            saveData();
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line; boolean first = true;
            while ((line = reader.readLine()) != null) {
                if (first) { first = false; continue; }
                String[] values = line.split(",", 10);
                if (values.length >= 2) {
                    Object[] row = new Object[COLUMNS.length];
                    for (int i = 0; i < Math.min(values.length, COLUMNS.length); i++) {
                        row[i] = values[i].replaceAll("^\"+|\"+$", "").replace("\"\"", "\"");
                    }
                    model.addRow(row);
                }
            }
        } catch (IOException e) {
            model.addRow(new Object[]{"1", "John", "Doe", "john@company.com", "555-0101", "Engineering", "Software Engineer", "$85,000", "2023-01-15", "Active"});
        }
    }
}
