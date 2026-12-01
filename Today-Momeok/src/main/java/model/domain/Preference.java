package model.domain;

public class Preference {
    private final String userId;
    private final int foodId;

    public Preference(String userId, int foodId) {
        this.userId = userId;
        this.foodId = foodId;
    }

    public String getUserId() {
        return userId;
    }

    public int getFoodId() {
        return foodId;
    }
}
