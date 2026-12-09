package plans;

import subsModel.BasePlan;

public class PremiumPlan extends BasePlan {

    public PremiumPlan() {
        super("Premium", 36.99, 4, "Ultra HD 4K");
    }

    @Override
    public String getBenefits() {
        return "Best quality on four devices at the same time with incredible quality";
    }
}
