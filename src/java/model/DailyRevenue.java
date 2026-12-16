package model;

/** Doanh thu cua mot ngay (dung cho bang thong ke theo ngay). */
public class DailyRevenue {
    private String date;
    private double total;

    public DailyRevenue(String date, double total) {
        this.date = date;
        this.total = total;
    }

    public String getDate() {
        return date;
    }

    public double getTotal() {
        return total;
    }
}
