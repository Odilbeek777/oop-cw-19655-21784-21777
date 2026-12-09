import factory.BasicPlanCreator;
import factory.PlanCreator;
import factory.PremiumPlanCreator;
import factory.StandardPlanCreator;
import subsModel.BasePlan;
import subsModel.Subscription;
import subsModel.BillingPeriod;
import subsModel.SubscriptionOrder;

public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to the App Subscription Service");

        PlanCreator[] creators = {
                new BasicPlanCreator(),
                new StandardPlanCreator(),
                new PremiumPlanCreator()
        };

        System.out.println("Available plans:");
        for (PlanCreator creator : creators) {
            Subscription plan = creator.orderPlan();
            if (plan instanceof BasePlan) {
                System.out.println(" - " + ((BasePlan) plan).getPlanInfo());
            }
        }

        SubscriptionOrder order = new SubscriptionOrder(new PremiumPlanCreator().orderPlan());
        order.setBillingPeriod(BillingPeriod.ANNUAL);
        System.out.println("\nTest order:\n" + order.getSummary());
    }
}
