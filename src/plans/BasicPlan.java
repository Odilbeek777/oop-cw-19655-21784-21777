package plans;

import subsModel.BasePlan;

public class BasicPlan extends BasePlan {

    public BasicPlan() {
        super("Basic", 4.99, 1, "HD 720p");
    }

    @Override
    public String getBenefits() {
        return "Good for watching alone on one device.";
    }
}
