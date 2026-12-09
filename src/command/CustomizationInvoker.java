package command;

import decorator.AdFreeAddOn;
import decorator.ExtraStorageAddOn;
import decorator.FamilySharingAddOn;
import decorator.OfflineDownloadAddOn;
import subsModel.OrderStatus;
import subsModel.SubscriptionOrder;

import java.util.ArrayDeque;
import java.util.Deque;

public class CustomizationInvoker {

    public static final int ADD_ON_COUNT = 4;

    private final SubscriptionOrder order;
    private final Deque<Command> history = new ArrayDeque<>();

    public CustomizationInvoker(SubscriptionOrder order) {
        if (order == null) {
            throw new IllegalArgumentException("Invoker needs an order to work with.");
        }
        this.order = order;
    }

    public boolean addAddOn(int choice) {
        if (choice < 1 || choice > ADD_ON_COUNT || !canChange()) {
            return false;
        }
        Command command = new AddAddOnCommand(order, choice);
        if (isAlreadyAdded(command.getName())) {
            return false;
        }
        command.execute();
        history.push(command);
        return true;
    }

    public boolean undo() {
        if (history.isEmpty() || !canChange()) {
            return false;
        }
        Command last = history.pop();
        last.undo();
        return true;
    }

    public boolean isAlreadyAdded(String addOnName) {
        for (Command command : history) {
            if (command.getName().equals(addOnName)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasAddOns() {
        return !history.isEmpty();
    }

    public String getAddOnMenu() {
        return String.format("1. %s (+$%.2f)%n2. %s (+$%.2f)%n3. %s (+$%.2f)%n4. %s (+$%.2f)",
                AdFreeAddOn.NAME, AdFreeAddOn.PRICE,
                OfflineDownloadAddOn.NAME, OfflineDownloadAddOn.PRICE,
                FamilySharingAddOn.NAME, FamilySharingAddOn.PRICE,
                ExtraStorageAddOn.NAME, ExtraStorageAddOn.PRICE);
    }

    private boolean canChange() {
        return order.getStatus() == OrderStatus.IN_PROGRESS;
    }
}
