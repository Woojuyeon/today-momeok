package model.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import model.domain.Food;

public interface FoodMapper {
    List<Food> searchAllFoods();

    List<Food> searchFoodsByName(@Param("namePattern") String namePattern);

    List<Food> searchFoodsByCategory(@Param("foodCategory") String foodCategory);

    Food findById(@Param("foodId") int foodId);

    int countByName(@Param("foodName") String foodName);

    int insertFood(Food food);

    int updateFood(Food food);

    int deleteFood(@Param("foodId") int foodId);
}
