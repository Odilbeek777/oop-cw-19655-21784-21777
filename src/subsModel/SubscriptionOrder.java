package subsModel;

public class SubscriptionOrder {

    private Subscription subscription;
    private BillingPeriod billingPeriod;
    private OrderStatus status;

    public SubscriptionOrder(Subscription plan) {
        if (plan == null) {
            throw new IllegalArgumentException("An order must start with a concrete plan");
        }
        this.subscription = plan;
        this.billingPeriod = BillingPeriod.MONTHLY;
        this.status = OrderStatus.IN_PROGRESS;
    }

    public Subscription getSubscription() {
        return subscription;
    }

    public void setSubscription(Subscription subscription) {
        checkCanBeChanged();
        if (subscription == null) {
            throw new IllegalArgumentException("Subscription must not be empty");
        }
        this.subscription = subscription;
    }

    public BillingPeriod getBillingPeriod() {
        return billingPeriod;
    }

    public void setBillingPeriod(BillingPeriod billingPeriod) {
        checkCanBeChanged();
        if (billingPeriod == null) {
            throw new IllegalArgumentException("Billing period must not be empty");
        }
        this.billingPeriod = billingPeriod;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public double getMonthlyPrice() {
        return subscription.getPrice();
    }

    public double getTotalPrice() {
        return billingPeriod.calculatePrice(getMonthlyPrice());
    }

    public void markAsPaid() {
        checkCanBeChanged();
        status = OrderStatus.PAID;
    }

    public void cancel() {
        checkCanBeChanged();
        status = OrderStatus.CANCELLED;
    }

    public String getSummary() {
        String summary = "Subscription: " + subscription.getDescription()
                + String.format("%nMonthly price: $%.2f", getMonthlyPrice())
                + "\nBilling period: " + billingPeriod.getDisplayName();
        if (billingPeriod.getDiscount() > 0) {
            summary += String.format(" (%d%% discount)", Math.round(billingPeriod.getDiscount() * 100));
        }
        summary += String.format("%nTotal to pay: $%.2f", getTotalPrice());
        return summary;
    }

    private void checkCanBeChanged() {
        if (status != OrderStatus.IN_PROGRESS) {
            throw new IllegalStateException("This order is already " + status.name().toLowerCase()
                    + " and cannot be changed");
        }
    }
}
