package plans;

import subsModel.BasePlan;

public class StandardPlan extends BasePlan {

    public StandardPlan() {
        super("Standard", 19.99, 2, "Full HD 1080p");
    }

    @Override
    public String getBenefits() {
        return "For great experience. Available on two devices at the same time.";
    }
}
