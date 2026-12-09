package decorator;

import subsModel.Subscription;

public class OfflineDownloadAddOn extends AddOnDecorator {

    public static final String NAME = "Offline downloads";
    public static final double PRICE = 1.50;

    public OfflineDownloadAddOn(Subscription wrapped) {
        super(wrapped, NAME, PRICE);
    }
}
