/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.productsalesapp;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author User
 */
public class ProductSalesApp extends JFrame {
    
    // Business Logic Interface
    public interface IProductSales {
        int calculateTotalSales(int[][] salesData);
        double calculateAverageSales(int[][] salesData);
        int findMaxSale(int[][] salesData);
        int findMinSale(int[][] salesData);
    }
    
    // Business Logic Implementation
    public class ProductSalesCalculator implements IProductSales {
        @Override
        public int calculateTotalSales(int[][] salesData) {
            int total = 0;
            for (int[] yearSales : salesData) {
                for (int sale : yearSales) {
                    total += sale;
                }
            }
            return total;
        }

        @Override
        public double calculateAverageSales(int[][] salesData) {
            int total = calculateTotalSales(salesData);
            int count = 0;
            for (int[] yearSales : salesData) {
                count += yearSales.length;
            }
            return count > 0 ? (double) total / count : 0;
        }

        @Override
        public int findMaxSale(int[][] salesData) {
            int max = Integer.MIN_VALUE;
            for (int[] yearSales : salesData) {
                for (int sale : yearSales) {
                    if (sale > max) {
                        max = sale;
                    }
                }
            }
            return max;
        }

        @Override
        public int findMinSale(int[][] salesData) {
            int min = Integer.MAX_VALUE;
            for (int[] yearSales : salesData) {
                for (int sale : yearSales) {
                    if (sale < min) {
                        min = sale;
                    }
                }
            }
            return min;
        }
        
        public int[] calculateSalesLimitStats(int[][] salesData, int limit) {
            int overLimit = 0;
            int underLimit = 0;
            
            for (int[] yearSales : salesData) {
                for (int sale : yearSales) {
                    if (sale > limit) {
                        overLimit++;
                    } else {
                        underLimit++;
                    }
                }
            }
            
            return new int[]{overLimit, underLimit};
        }
    }
    
    // GUI Components and Application Logic
    private ProductSalesCalculator productSalesCalculator;
    private final int SALES_LIMIT = 500;
    
    // GUI Components
    private JTextArea textArea;
    private JLabel totalSalesLabel;
    private JLabel averageSalesLabel;
    private JLabel salesOverLimitLabel;
    private JLabel salesUnderLimitLabel;
    private JLabel yearsProcessedLabel;
    
    private JButton loadButton;
    private JButton saveButton;
    
    private JMenuItem loadMenuItem;
    private JMenuItem saveMenuItem;
    private JMenuItem clearMenuItem;
    private JMenuItem exitMenuItem;
    
    // Sample product data from Question 2
    private int[][] productSales = {
        {300, 150, 700}, // Year 1: Microphone, Speakers, Mixing Desk
        {250, 200, 600}  // Year 2: Microphone, Speakers, Mixing Desk
    };
    
    /**
     * Creates new form ProductSalesApp
     */
    public ProductSalesApp() {
        productSalesCalculator = new ProductSalesCalculator();
        initializeGUI();
    }

    private void initializeGUI() {
        setTitle("Product Sales Application - Question 2");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);

        // Create and setup components
        createComponents();
        
        // Create menu bar
        createMenuBar();

        // Create main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Create button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(loadButton);
        buttonPanel.add(saveButton);

        // Create text area with scroll pane
        textArea = new JTextArea(15, 40);
        textArea.setEditable(true);
        JScrollPane scrollPane = new JScrollPane(textArea);

        // Create results panel
        JPanel resultsPanel = createResultsPanel();

        // Add components to main panel
        mainPanel.add(buttonPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(resultsPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void createComponents() {
        // Create buttons
        loadButton = new JButton("Load Product Data");
        saveButton = new JButton("Save Product Data");
        
        // Add action listeners to buttons
        loadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadProductData();
            }
        });
        
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveProductData();
            }
        });
        
        // Create labels
        totalSalesLabel = new JLabel("Total Sales: 0");
        averageSalesLabel = new JLabel("Average Sales: 0");
        salesOverLimitLabel = new JLabel("Sales over limit: 0");
        salesUnderLimitLabel = new JLabel("Sales under limit: 0");
        yearsProcessedLabel = new JLabel("Years Processed: 0");
    }

    private JPanel createResultsPanel() {
        JPanel resultsPanel = new JPanel(new GridLayout(6, 1, 5, 5));
        resultsPanel.setBorder(BorderFactory.createTitledBorder("Sales Results"));

        resultsPanel.add(totalSalesLabel);
        resultsPanel.add(averageSalesLabel);
        resultsPanel.add(salesOverLimitLabel);
        resultsPanel.add(salesUnderLimitLabel);
        resultsPanel.add(new JLabel()); // Empty space
        resultsPanel.add(yearsProcessedLabel);

        return resultsPanel;
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // File menu
        JMenu fileMenu = new JMenu("File");
        exitMenuItem = new JMenuItem("Exit");
        exitMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // Tools menu
        JMenu toolsMenu = new JMenu("Tools");
        loadMenuItem = new JMenuItem("Load Product Data");
        saveMenuItem = new JMenuItem("Save Product Data");
        clearMenuItem = new JMenuItem("Clear");

        // Add action listeners for menu items
        loadMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadProductData();
            }
        });
        
        saveMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveProductData();
            }
        });
        
        clearMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearData();
            }
        });

        // Add items to menus
        fileMenu.add(exitMenuItem);
        toolsMenu.add(loadMenuItem);
        toolsMenu.add(saveMenuItem);
        toolsMenu.add(clearMenuItem);

        // Add menus to menu bar
        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);

        setJMenuBar(menuBar);
    }

    private void loadProductData() {
        // Display the product data in text area
        StringBuilder sb = new StringBuilder();
        sb.append("QUESTION 2 - PRODUCT SALES DATA\n");
        sb.append("================================\n\n");
        sb.append(String.format("%-15s %-12s %-12s %-12s\n", 
            "Year", "Microphone", "Speakers", "Mixing Desk"));
        sb.append("-------------------------------------------------\n");
        
        for (int year = 0; year < productSales.length; year++) {
            sb.append(String.format("Sales for year %-2d", year + 1));
            for (int product = 0; product < productSales[year].length; product++) {
                sb.append(String.format(" %-12d", productSales[year][product]));
            }
            sb.append("\n");
        }
        
        textArea.setText(sb.toString());
        
        // Calculate and display statistics
        calculateAndDisplayStatistics();
    }

    private void calculateAndDisplayStatistics() {
        // Calculate statistics using ProductSalesCalculator class
        int totalSales = productSalesCalculator.calculateTotalSales(productSales);
        double averageSales = productSalesCalculator.calculateAverageSales(productSales);
        int[] limitStats = productSalesCalculator.calculateSalesLimitStats(productSales, SALES_LIMIT);
        int salesOverLimit = limitStats[0];
        int salesUnderLimit = limitStats[1];
        
        // Format average to 0 decimal places
        DecimalFormat df = new DecimalFormat("#");
        String formattedAverage = df.format(averageSales);

        // Update labels
        totalSalesLabel.setText("Total Sales: " + totalSales);
        averageSalesLabel.setText("Average Sales: " + formattedAverage);
        salesOverLimitLabel.setText("Sales over limit: " + salesOverLimit);
        salesUnderLimitLabel.setText("Sales under limit: " + salesUnderLimit);
        yearsProcessedLabel.setText("Years Processed: " + productSales.length);
    }

    private void saveProductData() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Product Data");
        fileChooser.setSelectedFile(new File("data.txt"));
        
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Text Files", "txt");
        fileChooser.setFileFilter(filter);
        
        int userSelection = fileChooser.showSaveDialog(this);
        
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            
            try (PrintWriter writer = new PrintWriter(new FileWriter(fileToSave))) {
                writer.println("DATA LOG");
                writer.println("*****************************");
                writer.println(totalSalesLabel.getText());
                writer.println(averageSalesLabel.getText());
                writer.println(salesOverLimitLabel.getText());
                writer.println(salesUnderLimitLabel.getText());
                writer.println("*****************************");
                
                JOptionPane.showMessageDialog(this, 
                    "Data saved successfully to " + fileToSave.getName(), 
                    "Save Successful", 
                    JOptionPane.INFORMATION_MESSAGE);
                    
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, 
                    "Error saving file: " + ex.getMessage(), 
                    "Save Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearData() {
        textArea.setText("");
        totalSalesLabel.setText("Total Sales: 0");
        averageSalesLabel.setText("Average Sales: 0");
        salesOverLimitLabel.setText("Sales over limit: 0");
        salesUnderLimitLabel.setText("Sales under limit: 0");
        yearsProcessedLabel.setText("Years Processed: 0");
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ProductSalesApp().setVisible(true);
            }
        });
    }
}