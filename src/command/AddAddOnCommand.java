package commands;

import decorator.AdFreeAddOn;
import decorator.ExtraStorageAddOn;
import decorator.FamilySharingAddOn;
import decorator.OfflineDownloadAddOn;
import subsModel.Subscription;
import subsModel.SubscriptionOrder;

// Adds one add-on to the order.
// Before adding, it remembers the old subscription, so undo just puts it back.
public class AddAddOnCommand implements Command {

    private final SubscriptionOrder order;
    private final int addOnChoice;
    private Subscription previous;

    public AddAddOnCommand(SubscriptionOrder order, int addOnChoice) {
        this.order = order;
        this.addOnChoice = addOnChoice;
    }

    @Override
    public void execute() {
        previous = order.getSubscription();
        order.setSubscription(createAddOn(previous));
    }

    @Override
    public void undo() {
        if (previous != null) {
            order.setSubscription(previous);
        }
    }

    @Override
    public String getName() {
        switch (addOnChoice) {
            case 1:
                return AdFreeAddOn.NAME;
            case 2:
                return OfflineDownloadAddOn.NAME;
            case 3:
                return FamilySharingAddOn.NAME;
            case 4:
                return ExtraStorageAddOn.NAME;
            default:
                return "Unknown add-on";
        }
    }

    private Subscription createAddOn(Subscription current) {
        switch (addOnChoice) {
            case 1:
                return new AdFreeAddOn(current);
            case 2:
                return new OfflineDownloadAddOn(current);
            case 3:
                return new FamilySharingAddOn(current);
            case 4:
                return new ExtraStorageAddOn(current);
            default:
                throw new IllegalArgumentException("There is no add-on number " + addOnChoice);
        }
    }
}