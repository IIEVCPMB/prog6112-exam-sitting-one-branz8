/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.productsalesapp;

/**
 *
 * @author User
 */
public interface IProductSales {
    int calculateTotalSales(int[][] salesData);
    double calculateAverageSales(int[][] salesData);
    int findMaxSale(int[][] salesData);
    int findMinSale(int[][] salesData);
}