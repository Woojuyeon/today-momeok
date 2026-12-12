package model.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import org.apache.ibatis.exceptions.PersistenceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import model.domain.Food;
import model.mapper.FoodMapper;
import model.util.MyBatisSessions;

public class FoodDAO {
    private static final Logger LOGGER = LoggerFactory.getLogger(FoodDAO.class);

    public List<Food> searchAllFoods() {
        return read(FoodMapper::searchAllFoods, new ArrayList<>());
    }

    public List<Food> searchFoodsByName(String foodName) {
        return read(mapper -> mapper.searchFoodsByName("%" + foodName + "%"), new ArrayList<>());
    }

    public List<Food> searchFoodsByCategory(String foodCategory) {
        return read(mapper -> mapper.searchFoodsByCategory(foodCategory), new ArrayList<>());
    }

    public Food findById(int foodId) {
        return read(mapper -> mapper.findById(foodId), null);
    }

    public boolean existsFoodName(String foodName) {
        return read(mapper -> mapper.countByName(foodName) > 0, false);
    }

    public Food insertFood(Food food) throws SQLException {
        write(mapper -> mapper.insertFood(food));
        return food;
    }

    public Food updateFood(Food food) throws SQLException {
        write(mapper -> mapper.updateFood(food));
        return food;
    }

    public int deleteFood(int foodId) throws SQLException {
        return write(mapper -> mapper.deleteFood(foodId));
    }

    private <T> T read(Function<FoodMapper, T> query, T fallback) {
        try {
            return MyBatisSessions.read(FoodMapper.class, query);
        } catch (PersistenceException e) {
            LOGGER.warn("음식 조회 실패", e);
            return fallback;
        }
    }

    private int write(Function<FoodMapper, Integer> operation) throws SQLException {
        try {
            return MyBatisSessions.write(FoodMapper.class, operation);
        } catch (PersistenceException e) {
            throw MyBatisSessions.toSQLException(e);
        }
    }
}
