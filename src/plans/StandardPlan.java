package plans;

import subsModel.BasePlan;

public class StandardPlan extends BasePlan {

    public StandardPlan() {
        super("Standard", 18.99, 2, "Full HD 1080p");
    }

    @Override
    public String getBenefits() {
        return "Watch on two devices at the same time with smooth quality";
    }
}