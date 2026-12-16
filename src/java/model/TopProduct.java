package model;

/** Mot mon an ban chay: tong so luong da ban va doanh thu dem ve. */
public class TopProduct {
    private String productName;
    private int quantitySold;
    private double revenue;

    public TopProduct(String productName, int quantitySold, double revenue) {
        this.productName = productName;
        this.quantitySold = quantitySold;
        this.revenue = revenue;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantitySold() {
        return quantitySold;
    }

    public double getRevenue() {
        return revenue;
    }
}
