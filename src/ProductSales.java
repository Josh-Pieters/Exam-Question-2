public class ProductSales implements IProductSales
{
    private int[][] productSales;
    private int SALES_LIMIT = 500;

    public ProductSales()
    {
        this.productSales = new int[][] {{300,150,700},{250,200,600}};
    }

    @Override
    public int[][] getProductSales()
    {
        return productSales;
    }

    @Override
    public int getTotalSales()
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
    public int getSalesOverLimit() {
        int count =0;
        for (int i = 0; i < productSales.length; i++)
        {

            for (int j = 0; j < productSales[i].length; j++)
            {
                if (productSales[i][j] > SALES_LIMIT)
                {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public int getSalesUnderLimit() {
        int count =0;
        for (int i = 0; i < productSales.length; i++)
        {

            for (int j = 0; j < productSales[i].length; j++)
            {
                if (productSales[i][j] <= SALES_LIMIT)
                {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public int getProductsProcessed() {
        return productSales.length;
    }

    @Override
    public double getAverageSales() {
        int average;
        int total = 0;
        total = getTotalSales();
        average = total / 6;
        return average;
    }
}
