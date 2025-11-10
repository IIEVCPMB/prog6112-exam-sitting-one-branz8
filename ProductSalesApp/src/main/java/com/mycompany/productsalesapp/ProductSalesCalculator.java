/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.productsalesapp;

/**
 *
 * @author User
 */
public class ProductSalesCalculator implements IProductSales {
    
    public int calculateTotalSales(int[][] salesData) {
        int total = 0;
        for (int[] yearSales : salesData) {
            for (int sale : yearSales) {
                total += sale;
            }
        }
        return total;
    }

    public double calculateAverageSales(int[][] salesData) {
        int total = calculateTotalSales(salesData);
        int count = 0;
        for (int[] yearSales : salesData) {
            count += yearSales.length;
        }
        return count > 0 ? (double) total / count : 0;
    }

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
    
    // Additional methods for Question 2.4 - Advanced analytics
    public double calculateYearlyGrowth(int[][] salesData) {
        if (salesData.length < 2) return 0;
        
        int firstYearTotal = 0;
        int lastYearTotal = 0;
        
        // Calculate first year total
        for (int sale : salesData[0]) {
            firstYearTotal += sale;
        }
        
        // Calculate last year total
        for (int sale : salesData[salesData.length - 1]) {
            lastYearTotal += sale;
        }
        
        if (firstYearTotal == 0) return 0;
        
        return ((double)(lastYearTotal - firstYearTotal) / firstYearTotal) * 100;
    }
    
    public int findBestSellingProduct(int[][] salesData) {
        if (salesData.length == 0 || salesData[0].length == 0) return -1;
        
        int[] productTotals = new int[salesData[0].length];
        
        for (int i = 0; i < salesData.length; i++) {
            for (int j = 0; j < salesData[i].length; j++) {
                productTotals[j] += salesData[i][j];
            }
        }
        
        int bestProductIndex = 0;
        int maxSales = productTotals[0];
        
        for (int i = 1; i < productTotals.length; i++) {
            if (productTotals[i] > maxSales) {
                maxSales = productTotals[i];
                bestProductIndex = i;
            }
        }
        
        return bestProductIndex;
    }
    
    public String generateSalesReport(int[][] salesData, int limit) {
        StringBuilder report = new StringBuilder();
        
        int totalSales = calculateTotalSales(salesData);
        double averageSales = calculateAverageSales(salesData);
        int maxSale = findMaxSale(salesData);
        int minSale = findMinSale(salesData);
        int[] limitStats = calculateSalesLimitStats(salesData, limit);
        double growth = calculateYearlyGrowth(salesData);
        int bestProduct = findBestSellingProduct(salesData);
        
        String[] products = {"Microphone", "Speakers", "Mixing Desk"};
        
        report.append("COMPREHENSIVE SALES REPORT\n");
        report.append("==========================\n\n");
        report.append(String.format("Total Sales: %,d\n", totalSales));
        report.append(String.format("Average Sales: %,.0f\n", averageSales));
        report.append(String.format("Maximum Sale: %,d\n", maxSale));
        report.append(String.format("Minimum Sale: %,d\n", minSale));
        report.append(String.format("Sales Over Limit (%d): %,d\n", limit, limitStats[0]));
        report.append(String.format("Sales Under Limit (%d): %,d\n", limit, limitStats[1]));
        report.append(String.format("Yearly Growth: %+.1f%%\n", growth));
        report.append(String.format("Best Selling Product: %s\n", 
            bestProduct >= 0 && bestProduct < products.length ? products[bestProduct] : "N/A"));
        report.append(String.format("Years Processed: %d\n", salesData.length));
        
        return report.toString();
    }

    public int TotalSales(int[][] productSales) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public double AverageSales(int[][] productSales) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int MaxSale(int[][] productSales) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int MinSale(int[][] productSales) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}