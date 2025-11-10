package com.mycompany.productsalesreport;

import org.junit.Test;
import static org.junit.Assert.*;

public class ProductSalesTest {
    
    private ProductSales productSales = new ProductSales();
    
    @Test
    public void CalculateTotalSales_ReturnsTotalSales() {
        int[][] productSalesData = {
            {300, 150, 700}, // YEAR 1: QUARTER 1, QUARTER 2, QUARTER 3
            {250, 200, 600}  // YEAR 2: QUARTER 1, QUARTER 2, QUARTER 3
        };
        int expectedTotal = 2200;
        
        int actualTotal = productSales.TotalSales(productSalesData);
        
        assertEquals(expectedTotal, actualTotal);
    }
    
    @Test
    public void AverageSales_ReturnsAverageProductsSales() {
        int[][] productSalesData = {
            {300, 150, 700},
            {250, 200, 600}
        };
        double expectedAverage = 366.67;
        
        double actualAverage = productSales.AverageSales(productSalesData);
        
        assertEquals(expectedAverage, actualAverage, 0.01);
    }
}