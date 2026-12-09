package factory;

import plans.StandardPlan;
import subsModel.Subscription;

public class StandardPlanCreator extends PlanCreator {

    @Override
    protected Subscription createPlan() {
        return new StandardPlan();
    }
}
