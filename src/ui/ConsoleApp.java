package ui;

import command.CustomizationInvoker;
import factory.BasicPlanCreator;
import factory.PlanCreator;
import factory.PremiumPlanCreator;
import factory.StandardPlanCreator;
import subsModel.BasePlan;
import subsModel.Subscription;
import notification.ConsoleNotification;
import notification.OrderNotifier;
import payment.CardPayment;
import payment.PaymentFailedException;
import payment.PaymentMethod;
import payment.WalletPayment;
import subsModel.BillingPeriod;
import subsModel.OrderStatus;
import subsModel.SubscriptionOrder;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleApp {
    private static final double DEMO_CARD_BALANCE = 500.00;
    private static final double DEMO_WALLET_BALANCE = 50.00;

    private InputReader input;
    private OrderNotifier notifier;
    private PlanCreator[] creators;
    private List<SubscriptionOrder> orders = new ArrayList<>();

    public ConsoleApp() {
        this.input = new InputReader(new Scanner(System.in));
        this.notifier = new OrderNotifier();
        this.notifier.addObserver(new ConsoleNotification("App"));
        this.creators = new PlanCreator[] {
                new BasicPlanCreator(),
                new StandardPlanCreator(),
                new PremiumPlanCreator()
        };
    }

    public void start() {

        System.out.println("   Welcome to the App Subscription Service");

        boolean running = true;
        while (running) {
            processOneOrder();
            System.out.println();
            System.out.println("1. Start a new order");
            System.out.println("2. Exit");
            int choice = input.readInt("Your choice: ", 1, 2);
            if (choice == 2) {
                running = false;
            }
        }
        printOrderHistory();
        System.out.println("Thank you for using the App Subscription Service. Goodbye!");
    }

    private void processOneOrder() {
        SubscriptionOrder order = choosePlan();
        orders.add(order);
        chooseAddOns(order);
        chooseBillingPeriod(order);
        placeOrCancel(order);
    }

    private SubscriptionOrder choosePlan() {
        System.out.println();
        System.out.println("Step 1. Choose a subscription plan:");
        for (int i = 0; i < creators.length; i++) {
            Subscription plan = creators[i].orderPlan();
            if (plan instanceof BasePlan) {
                System.out.println((i + 1) + ". " + ((BasePlan) plan).getPlanInfo());
            } else {
                System.out.println((i + 1) + ". " + plan.getDescription());
            }
        }
        int choice = input.readInt("Your choice (1-" + creators.length + "): ", 1, creators.length);
        Subscription plan = creators[choice - 1].orderPlan();
        SubscriptionOrder order = new SubscriptionOrder(plan);
        notifier.notifyObservers("You chose the " + plan.getDescription() + ". Price: $"
                + String.format("%.2f", order.getMonthlyPrice()) + " per month.");
        return order;
    }

    private void chooseAddOns(SubscriptionOrder order) {
        CustomizationInvoker invoker = new CustomizationInvoker(order);
        boolean choosing = true;
        while (choosing) {
            System.out.println();
            System.out.println("Step 2. Add optional add-ons:");
            System.out.println(invoker.getAddOnMenu());
            int maxChoice = CustomizationInvoker.ADD_ON_COUNT;
            if (invoker.hasAddOns()) {
                maxChoice = CustomizationInvoker.ADD_ON_COUNT + 1;
                System.out.println(maxChoice + ". Undo the last add-on");
            }
            System.out.println("0. Continue to billing");
            int choice = input.readInt("Your choice: ", 0, maxChoice);

            if (choice == 0) {
                choosing = false;
            } else if (choice == CustomizationInvoker.ADD_ON_COUNT + 1) {
                if (invoker.undo()) {
                    notifier.notifyObservers("The last add-on was removed. Now: "
                            + order.getSubscription().getDescription() + ". Price: $"
                            + String.format("%.2f", order.getMonthlyPrice()) + " per month.");
                } else {
                    System.out.println("There is nothing to undo.");
                }
            } else {
                if (invoker.addAddOn(choice)) {
                    notifier.notifyObservers("Add-on added. Now: "
                            + order.getSubscription().getDescription() + ". Price: $"
                            + String.format("%.2f", order.getMonthlyPrice()) + " per month.");
                } else {
                    System.out.println("This add-on has already been added.");
                }
            }
        }
    }

    private void chooseBillingPeriod(SubscriptionOrder order) {
        System.out.println();
        System.out.println("Step 3. Choose a billing period:");
        System.out.println("1. " + BillingPeriod.MONTHLY.getDisplayName() + " (pay every month)");
        System.out.println("2. " + BillingPeriod.ANNUAL.getDisplayName() + " (pay for 12 months, "
                + Math.round(BillingPeriod.ANNUAL.getDiscount() * 100) + "% discount)");
        int choice = input.readInt("Your choice (1-2): ", 1, 2);
        if (choice == 1) {
            order.setBillingPeriod(BillingPeriod.MONTHLY);
        } else {
            order.setBillingPeriod(BillingPeriod.ANNUAL);
        }
        notifier.notifyObservers("Billing period: " + order.getBillingPeriod().getDisplayName()
                + ". Total to pay: $" + String.format("%.2f", order.getTotalPrice()) + ".");
    }

    private void placeOrCancel(SubscriptionOrder order) {
        System.out.println();
        System.out.println("Step 4. Your order:");
        System.out.println(order.getSummary());
        System.out.println();
        System.out.println("1. Place the order and pay");
        System.out.println("2. Cancel the order");
        int choice = input.readInt("Your choice (1-2): ", 1, 2);
        if (choice == 1) {
            payForOrder(order);
        } else {
            order.cancel();
            notifier.notifyObservers("Your order was cancelled. You were not charged.");
        }
    }

    private void payForOrder(SubscriptionOrder order) {
        while (order.getStatus() == OrderStatus.IN_PROGRESS) {
            System.out.println();
            System.out.println("Step 5. Choose a payment method:");
            System.out.println("1. Bank card");
            System.out.println("2. E-wallet");
            System.out.println("3. Cancel the order");
            int choice = input.readInt("Your choice (1-3): ", 1, 3);

            if (choice == 3) {
                order.cancel();
                notifier.notifyObservers("Your order was cancelled. You were not charged.");
            } else {
                PaymentMethod method = createPaymentMethod(choice);
                try {
                    method.pay(order.getTotalPrice());
                    order.markAsPaid();
                    notifier.notifyObservers("Order placed! You paid $"
                            + String.format("%.2f", order.getTotalPrice()) + " with "
                            + method.getMethodName() + " for: " + order.getSubscription().getDescription() + ".");
                } catch (PaymentFailedException e) {
                    notifier.notifyObservers("Payment failed: " + e.getMessage()
                            + " Please choose another payment method.");
                }
            }
        }
    }

    private PaymentMethod createPaymentMethod(int choice) {
        if (choice == 1) {
            String cardNumber = input.readDigits("Card number (16 digits): ", 16);
            String holderName = input.readText("Card holder name: ");
            return new CardPayment(cardNumber, holderName, DEMO_CARD_BALANCE);
        } else {
            System.out.println("1. Payme");
            System.out.println("2. Click");
            int walletChoice = input.readInt("Your choice (1-2): ", 1, 2);
            String walletName = "Payme";
            if (walletChoice == 2) {
                walletName = "Click";
            }
            String phoneNumber = input.readDigits("Phone number (12 digits, e.g. 998901234567): ", 12);
            return new WalletPayment(walletName, phoneNumber, DEMO_WALLET_BALANCE);
        }
    }

    private void printOrderHistory() {
        System.out.println();
        System.out.println("========== Your orders ==========");
        for (int i = 0; i < orders.size(); i++) {
            SubscriptionOrder order = orders.get(i);
            System.out.println((i + 1) + ". " + order.getSubscription().getDescription() + " | "
                    + order.getBillingPeriod().getDisplayName() + " | $"
                    + String.format("%.2f", order.getTotalPrice()) + " | " + order.getStatus());
        }
        System.out.println("=================================");
    }
}
