package subsModel;

public enum BillingPeriod {

    MONTHLY("Monthly", 1, 0.0),
    ANNUAL("Annual", 12, 0.20);

    private final String displayName;
    private final int months;
    private final double discount;

    BillingPeriod(String displayName, int months, double discount) {
        this.displayName = displayName;
        this.months = months;
        this.discount = discount;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getMonths() {
        return months;
    }

    public double getDiscount() {
        return discount;
    }

    public double calculatePrice(double monthlyPrice) {
        double total = monthlyPrice * months * (1 - discount);
        return Math.round(total * 100) / 100.0;
    }
}
