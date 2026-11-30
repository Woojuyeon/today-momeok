package model.domain;

public class Food {
    private int foodId;
    private String foodName;
    private String foodCategory;
    private int foodCalories;
    private byte[] foodImage;
    private String foodImageExt;

    public Food() {
    }

    public Food(int foodId, String foodName, String foodCategory,
                int foodCalories, byte[] foodImage) {
        this.foodId = foodId;
        this.foodName = foodName;
        this.foodCategory = foodCategory;
        this.foodCalories = foodCalories;
        this.foodImage = foodImage;
    }

    public Food(int foodId, String foodName, String foodCategory,
                int foodCalories, byte[] foodImage, String foodImageExt) {
        this.foodId = foodId;
        this.foodName = foodName;
        this.foodCategory = foodCategory;
        this.foodCalories = foodCalories;
        this.foodImage = foodImage;
        this.foodImageExt = foodImageExt;
    }

    public int getFoodId() {
        return foodId;
    }

    public void setFoodId(int foodId) {
        this.foodId = foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public String getFoodCategory() {
        return foodCategory;
    }

    public void setFoodCategory(String foodCategory) {
        this.foodCategory = foodCategory;
    }

    public int getFoodCalories() {
        return foodCalories;
    }

    public void setFoodCalories(int foodCalories) {
        this.foodCalories = foodCalories;
    }

    public byte[] getFoodImage() {
        return foodImage;
    }

    public void setFoodImage(byte[] foodImage) {
        this.foodImage = foodImage;
    }

    public String getFoodImageExt() {
        return foodImageExt;
    }

    public void setFoodImageExt(String foodImageExt) {
        this.foodImageExt = foodImageExt;
    }
}