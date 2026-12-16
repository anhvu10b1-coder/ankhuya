package model;

/** Doanh thu cua mot danh muc mon an. */
public class CategoryRevenue {
    private String categoryName;
    private double total;

    public CategoryRevenue(String categoryName, double total) {
        this.categoryName = categoryName;
        this.total = total;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public double getTotal() {
        return total;
    }
}
