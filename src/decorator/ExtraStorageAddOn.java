package decorator;

import subsModel.Subscription;

public class ExtraStorageAddOn extends AddOnDecorator {

    public static final String NAME = "Extra storage";
    public static final double PRICE = 1.00;

    public ExtraStorageAddOn(Subscription wrapped) {
        super(wrapped, NAME, PRICE);
    }
}
