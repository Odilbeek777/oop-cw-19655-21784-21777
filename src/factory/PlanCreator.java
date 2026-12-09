package factory;

import subsModel.Subscription;

public abstract class PlanCreator {

    protected abstract Subscription createPlan();

    public Subscription orderPlan() {
        Subscription plan = createPlan();
        if (plan == null) {
            throw new IllegalStateException("The plan could not be created ");
        }
        return plan;
    }
}
