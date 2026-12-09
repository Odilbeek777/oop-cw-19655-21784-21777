package factory;

import plans.BasicPlan;
import subsModel.Subscription;

public class BasicPlanCreator extends PlanCreator {

    @Override
    protected Subscription createPlan() {
        return new BasicPlan();
    }
}
