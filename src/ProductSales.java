public class ProductSales implements IProduct
{
    private int[][] productSales;

    public ProductSales(int[][] productSales)
    {
        this.productSales = productSales;
    }

    public int[][] getProductSales()
    {
        return productSales;
    }

    @Override
    public int totalSales(int[][] productSales)
    {
        int total = 0;
        for (int i = 0; i < productSales.length; i++)
        {

            for (int j = 0; j < productSales[i].length; j++)
            {
                total += productSales[i][j];
            }
        }
        return total;
    }

    @Override
    public double averageSales(int[][] productSales)
    {
        int average;
        int total = 0;
        for (int i = 0; i < productSales.length; i++)
        {

            for (int j = 0; j < productSales[i].length; j++)
            {
                total += productSales[i][j];
            }
        }
        average = total / 6;
        return average;
    }

    @Override
    public int maxSales(int[][] productSales)
    {
        int max = productSales[0][0];
        for (int i = 0; i < productSales.length; i++)
        {

            for (int j = 0; j < productSales[i].length; j++)
            {
                if (productSales[i][j] > max)
                {
                    max = productSales[i][j];
                }
            }
        }
        return max;
    }

    @Override
    public int minSales(int[][] productSales) {
        int min = productSales[0][0];
        for (int i = 0; i < productSales.length; i++)
        {

            for (int j = 0; j < productSales[i].length; j++)
            {
                if (productSales[i][j] < min)
                {
                    min = productSales[i][j];
                }
            }
        }
        return min;
    }
}
