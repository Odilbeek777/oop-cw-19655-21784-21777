package decorator;

import subsModel.Subscription;

public abstract class AddOnDecorator implements Subscription {

    protected final Subscription wrapped;
    private final String name;
    private final double addOnPrice;

    protected AddOnDecorator(Subscription wrapped, String name, double addOnPrice) {
        if (wrapped == null) {
            throw new IllegalArgumentException("An add-on must be added to a subscription.");
        }
        this.wrapped = wrapped;
        this.name = name;
        this.addOnPrice = addOnPrice;
    }

    public String getName() {
        return name;
    }

    public double getAddOnPrice() {
        return addOnPrice;
    }

    // e.g. "Premium plan" -> "Premium plan + Ad-free"
    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + " + name;
    }

    // price of everything inside + this add-on
    @Override
    public double getPrice() {
        double total = wrapped.getPrice() + addOnPrice;
        return Math.round(total * 100) / 100.0; // so we don't get 16.990000000000002
    }
}