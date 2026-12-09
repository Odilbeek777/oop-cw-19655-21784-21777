package decorator;

import subsModel.Subscription;

public class AdFreeAddOn extends AddOnDecorator {

    public static final String NAME = "Ad-free";
    public static final double PRICE = 2.00;

    public AdFreeAddOn(Subscription wrapped) {
        super(wrapped, NAME, PRICE);
    }
}
