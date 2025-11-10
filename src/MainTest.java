import static org.junit.jupiter.api.Assertions.*;

class MainTest {



    @org.junit.jupiter.api.Test
    void AverageSales_ReturnsAverageSales()
    {
        double total;
        int[][] SALES = {{300,150,700},{250,200,600}};
        ProductSales Stats = new ProductSales(SALES);
        total = Stats.averageSales(SALES);
        assertEquals(366, total, "The total should be 2200");
    }

    @org.junit.jupiter.api.Test
    void CalculateTotalSales_ReturnsTotalSales()
    {
        int total;
        int[][] SALES = {{300,150,700},{250,200,600}};
        ProductSales Stats = new ProductSales(SALES);
        total = Stats.totalSales(SALES);
        assertEquals(2200, total, "The total should be 2200");
    }
}