
package model.domain;

import java.io.Serializable;

public class Food implements Serializable {
    private static final long serialVersionUID = 1L;

    private int foodId;
    private String foodName;
    private String foodCategory;
    private int foodCalories;
    private byte[] foodImage;

    public Food() {}

    public Food(int foodId, String foodName, String foodCategory,
                int foodCalories, byte[] foodImage) {
        this.foodId = foodId;
        this.foodName = foodName;
        this.foodCategory = foodCategory;
        this.foodCalories = foodCalories;
        this.foodImage = foodImage;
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

    @Override
    public String toString() {
        return "Food [foodId=" + foodId
                + ", foodName=" + foodName
                + ", foodCategory=" + foodCategory
                + ", foodCalories=" + foodCalories
                + "]";
    }
}
