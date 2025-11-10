/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.productsalesreport;

/**
 *
 * @author User
 */
public interface IProduct {
    int TotalSales(int[][] productsales);
    double AverageSales(int[][] productsales);
    int MaxSale(int[][] productSales);
    int MinSale(int[][] productSales);
}