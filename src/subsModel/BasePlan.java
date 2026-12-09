package subsModel;

public abstract class BasePlan implements Subscription {

    private final String name;
    private final double price;
    private final int maxScreens;
    private final String videoQuality;

    protected BasePlan(String name, double price, int maxScreens, String videoQuality) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Plan name must not be empty.");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Plan price must be positive, got " + price);
        }
        if (maxScreens <= 0) {
            throw new IllegalArgumentException("Number of screens must be positive, got " + maxScreens);
        }
        this.name = name;
        this.price = price;
        this.maxScreens = maxScreens;
        this.videoQuality = videoQuality;
    }

    public String getName() {
        return name;
    }

    public int getMaxScreens() {
        return maxScreens;
    }

    public String getVideoQuality() {
        return videoQuality;
    }

    @Override
    public String getDescription() {
        return name + " plan";
    }

    @Override
    public double getPrice() {
        return price;
    }

    public String getPlanInfo() {
        return String.format("%s - $%.2f/month, %s, up to %d screen(s). %s",
                getDescription(), price, videoQuality, maxScreens, getBenefits());
    }

    public abstract String getBenefits();
}
