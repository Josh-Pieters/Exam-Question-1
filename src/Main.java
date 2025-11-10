public class Main
{
    public static void main(String[] args)
    {
        int[][] SALES = {{300,150,700},{250,200,600}};
        ProductSales Stats = new ProductSales(SALES);
        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("______________________________________");
        System.out.println("Total sales: \t" + Stats.totalSales(SALES));
        System.out.println("Average sales: \t" + Stats.averageSales(SALES));
        System.out.println("Total sales: \t" + Stats.maxSales(SALES));
        System.out.println("Total sales: \t" + Stats.minSales(SALES));
        System.out.println("______________________________________");
    }
}