package factory;

import plans.PremiumPlan;
import subsModel.Subscription;

public class PremiumPlanCreator extends PlanCreator {

    @Override
    protected Subscription createPlan() {
        return new PremiumPlan();
    }
}
