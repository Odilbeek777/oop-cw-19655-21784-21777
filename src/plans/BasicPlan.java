package plans;

import subsModel.BasePlan;

public class BasicPlan extends BasePlan {

    public BasicPlan() {
        super("Basic", 9.99, 1, "HD 720p");
    }

    @Override
    public String getBenefits() {
        return "Good for watching alone in a light room for better quality. Only in one device";
    }
}
