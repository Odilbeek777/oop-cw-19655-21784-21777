package decorator;

import subsModel.Subscription;

public class FamilySharingAddOn extends AddOnDecorator {

    public static final String NAME = "Family sharing";
    public static final double PRICE = 3.00;
    private static final int MAX_MEMBERS = 5;

    public FamilySharingAddOn(Subscription wrapped) {
        super(wrapped, NAME, PRICE);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " (up to " + MAX_MEMBERS + " members in one family)";
    }
}
