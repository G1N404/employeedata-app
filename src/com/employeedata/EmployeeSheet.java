package com.employeedata;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EmployeeSheet extends JScrollPane {
    private JTable table;
    private DefaultTableModel model;
    private boolean showGridlines = true;
    
    private static final String[] COLUMNS = {
        "ID", "First Name", "Last Name", "Email", "Phone", "Department", 
        "Position", "Salary", "Join Date", "Status"
    };
    
    public EmployeeSheet() {
        initTable();
        setViewportView(table);
        loadSampleData();
    }
    
    private void initTable() {
        model = new DefaultTableModel(COLUMNS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column != 0; // ID column read-only
            }
        };
        
        table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Monospaced", Font.PLAIN, 12));
        table.setGridColor(Color.LIGHT_GRAY);
        table.setShowGrid(showGridlines);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        // Header styling
        table.getTableHeader().setFont(new Font("Dialog", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(70, 130, 180));
        table.getTableHeader().setForeground(Color.WHITE);
        
        // Column widths
        int[] widths = {60, 120, 120, 180, 120, 100, 120, 100, 100, 80};
        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
    }
    
    private void loadSampleData() {
        DataModel.loadData(model);
        table.setModel(model);
    }
    
    public void clearSheet() {
        model.setRowCount(0);
    }
    
    public void toggleGridlines() {
        showGridlines = !showGridlines;
        table.setShowGrid(showGridlines);
        repaint();
    }
}
