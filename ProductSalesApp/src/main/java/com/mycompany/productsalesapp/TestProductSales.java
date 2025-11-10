/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.productsalesapp;

/**
 *
 * @author User
 */
public class TestProductSales {
    
    public static void main(String[] args) {
        System.out.println("=== PRODUCT SALES TEST ===");
        
        // Test data
        int[][] productSales = {
            {300, 150, 700},
            {250, 200, 600}
        };
        
        ProductSalesCalculator calculator = new ProductSalesCalculator();
        
        // Run tests
        System.out.println("Total Sales: " + calculator.calculateTotalSales(productSales));
        System.out.println("Average Sales: " + calculator.calculateAverageSales(productSales));
        System.out.println("Max Sale: " + calculator.findMaxSale(productSales));
        System.out.println("Min Sale: " + calculator.findMinSale(productSales));
        
        int[] limits = calculator.calculateSalesLimitStats(productSales, 500);
        System.out.println("Sales over 500: " + limits[0]);
        System.out.println("Sales under 500: " + limits[1]);
        
        System.out.println("=== TEST COMPLETE ===");
    }
}