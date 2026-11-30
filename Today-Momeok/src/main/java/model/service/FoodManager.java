package model.service;

import java.util.List;

import model.dao.FoodDAO;
import model.domain.Food;
import java.util.List;
import java.util.ArrayList;
import model.dao.FoodDAO;
import model.domain.Food;

public class FoodManager {

    private static FoodManager foodManager = new FoodManager();
    private FoodDAO foodDAO;
 // 음식 검색 (이름 + 카테고리)
    public List<Food> searchFoods(String foodName, String foodCategory) {

        // 이름과 카테고리가 모두 비어 있는 경우 전체 조회
        if ((foodName == null || foodName.trim().isEmpty())
                && (foodCategory == null || foodCategory.isEmpty())) {
            return foodDAO.searchAllFoods();
        }

        // 이름만 입력한 경우
        if (foodCategory == null || foodCategory.isEmpty()) {
            return foodDAO.searchFoodsByName(foodName.trim());
        }

        // 카테고리만 입력한 경우
        if (foodName == null || foodName.trim().isEmpty()) {
            return foodDAO.searchFoodsByCategory(foodCategory);
        }

        // 이름과 카테고리 모두 입력한 경우
        List<Food> foodList = foodDAO.searchFoodsByName(foodName.trim());
        List<Food> filteredList = new ArrayList<>();

        for (Food food : foodList) {
            if (foodCategory.equals(food.getFoodCategory())) {
                filteredList.add(food);
            }
        }

        return filteredList;
    }

    private FoodManager() {
        foodDAO = new FoodDAO();
    }

    public static FoodManager getInstance() {
        return foodManager;
    }

    // 음식 이름으로 검색
    public List<Food> searchFoodsByName(String foodName) {
        return foodDAO.searchFoodsByName(foodName);
    }

    // 음식 카테고리로 검색
    public List<Food> searchFoodsByCategory(String foodCategory) {
        return foodDAO.searchFoodsByCategory(foodCategory);
    }

 // 음식 ID로 상세 조회
    public Food findFoodById(int foodId) {
        return foodDAO.findById(foodId);
    }

    // 음식 이름 중복 확인
    public boolean existsFoodName(String foodName) {
        return foodDAO.existsFoodName(foodName);
    }

 // 음식 등록
    public Food insertFood(Food food) {
        try {
            return foodDAO.insertFood(food);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // 음식 수정
    public Food updateFood(Food food) {
        try {
            return foodDAO.updateFood(food);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // 음식 삭제
    public int deleteFood(int foodId) {
        try {
            return foodDAO.deleteFood(foodId);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}