package model.service;

import java.util.List;

import model.dao.PreferenceDAO;
import model.domain.Food;

public class PreferenceManager {
    private static final PreferenceManager INSTANCE = new PreferenceManager();

    private final PreferenceDAO preferenceDAO = new PreferenceDAO();

    private PreferenceManager() {
    }

    public static PreferenceManager getInstance() {
        return INSTANCE;
    }

    public List<Food> getLikeFood(String userId) {
        return preferenceDAO.findLikes(userId);
    }

    public List<Food> getHateFood(String userId) {
        return preferenceDAO.findHates(userId);
    }

    public boolean addLikeFood(String userId, int foodId) throws Exception {
        return preferenceDAO.addLike(userId, foodId);
    }

    public boolean addHateFood(String userId, int foodId) throws Exception {
        return preferenceDAO.addHate(userId, foodId);
    }

    public int addLikeFoods(String userId, List<Integer> foodIds) throws Exception {
        return preferenceDAO.addLikes(userId, foodIds);
    }

    public int addHateFoods(String userId, List<Integer> foodIds) throws Exception {
        return preferenceDAO.addHates(userId, foodIds);
    }

    public boolean deleteLikeFood(String userId, int foodId) throws Exception {
        return preferenceDAO.deleteLike(userId, foodId);
    }

    public boolean deleteHateFood(String userId, int foodId) throws Exception {
        return preferenceDAO.deleteHate(userId, foodId);
    }
}
