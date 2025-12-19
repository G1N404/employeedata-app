package com.employeedata;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class MainApp extends JFrame {
    private EmployeeSheet employeeSheet;
    private UpdateManager updateManager;
    
    public MainApp() {
        setTitle("Employee Data Manager v1.0");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initComponents();
        setupMenus();
        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                DataModel.saveData();
                super.windowClosing(e);
            }
        });
    }
    
    private void initComponents() {
        employeeSheet = new EmployeeSheet();
        updateManager = new UpdateManager();
        
        add(employeeSheet, BorderLayout.CENTER);
    }
    
    private void setupMenus() {
        JMenuBar menuBar = new JMenuBar();
        
        // File Menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem newItem = new JMenuItem("New");
        JMenuItem openItem = new JMenuItem("Open...");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem saveAsItem = new JMenuItem("Save As...");
        JMenuItem exitItem = new JMenuItem("Exit");
        
        newItem.addActionListener(e -> employeeSheet.clearSheet());
        saveItem.addActionListener(e -> DataModel.saveData());
        exitItem.addActionListener(e -> System.exit(0));
        
        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.addSeparator();
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        
        // Edit Menu
        JMenu editMenu = new JMenu("Edit");
        JMenuItem cutItem = new JMenuItem("Cut");
        JMenuItem copyItem = new JMenuItem("Copy");
        JMenuItem pasteItem = new JMenuItem("Paste");
        JMenuItem undoItem = new JMenuItem("Undo");
        JMenuItem redoItem = new JMenuItem("Redo");
        
        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);
        editMenu.addSeparator();
        editMenu.add(undoItem);
        editMenu.add(redoItem);
        
        // View Menu
        JMenu viewMenu = new JMenu("View");
        JCheckBoxMenuItem gridlinesItem = new JCheckBoxMenuItem("Gridlines", true);
        gridlinesItem.addActionListener(e -> employeeSheet.toggleGridlines());
        
        viewMenu.add(gridlinesItem);
        
        // Software Update Menu
        JMenu updateMenu = new JMenu("Software Update");
        JMenuItem checkUpdateItem = new JMenuItem("Check for Updates...");
        checkUpdateItem.addActionListener(e -> updateManager.checkUpdates());
        
        updateMenu.add(checkUpdateItem);
        
        // Help Menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAboutDialog());
        
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(viewMenu);
        menuBar.add(updateMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this,
            "Employee Data Manager v1.0\nJava Swing Spreadsheet Application\nBuilt for Linux",
            "About", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new MainApp().setVisible(true);
        });
    }
}
