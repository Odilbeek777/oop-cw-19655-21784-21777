package factory;

import subsModel.Subscription;

public abstract class PlanCreator {

    protected abstract Subscription createPlan();

    public Subscription orderPlan() {
        Subscription plan = createPlan();
        if (plan == null) {
            throw new IllegalStateException("The plan can not be created ");
        }
        return plan;
    }
}
