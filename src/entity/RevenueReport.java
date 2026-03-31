package entity;

public class RevenueReport {
    private final String date;
    private final double revenue;

    public RevenueReport(String date, double revenue) {
        this.date = date;
        this.revenue = revenue;
    }

    public String getDate() {
        return this.date;
    }

    public double getRevenue() {
        return this.revenue;
    }
}
