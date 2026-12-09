package plans;

import subsModel.BasePlan;

public class PremiumPlan extends BasePlan {

    public PremiumPlan() {
        super("Premium", 14.99, 4, "Ultra HD 4K");
    }

    @Override
    public String getBenefits() {
        return "Best quality on four devices at the same time.";
    }
}
