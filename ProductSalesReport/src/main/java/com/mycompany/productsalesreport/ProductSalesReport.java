/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.productsalesreport;

/**
 *
 * @author User
 */
public class ProductSalesReport {

    public static void main(String[] args) {
        // Sample data from the question - CORRECTED DATA STRUCTURE
        int[][] productSales = {
            {300, 150, 700}, // YEAR 1: QUARTER 1, QUARTER 2, QUARTER 3
            {250, 200, 600}  // YEAR 2: QUARTER 1, QUARTER 2, QUARTER 3
        };
        
        ProductSales calculator = new ProductSales();
        
        // Generate report - PASS THE DATA ARRAY TO EACH METHOD
        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("----------------------------------------");
        System.out.println("Total sales: " + calculator.TotalSales(productSales));
        System.out.println("Average sales: " + Math.round(calculator.AverageSales(productSales)));
        System.out.println("Maximum sale: " + calculator.MaxSale(productSales));
        System.out.println("Minimum sale: " + calculator.MinSale(productSales));
    }
}