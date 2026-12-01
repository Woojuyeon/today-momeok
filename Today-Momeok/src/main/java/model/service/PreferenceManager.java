package model.service;

import java.util.List;

import model.dao.PreferenceDAO;
import model.domain.Food;
import model.domain.Preference;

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
        return preferenceDAO.addLike(new Preference(userId, foodId));
    }

    public boolean addHateFood(String userId, int foodId) throws Exception {
        return preferenceDAO.addHate(new Preference(userId, foodId));
    }

    public boolean deleteLikeFood(String userId, int foodId) throws Exception {
        return preferenceDAO.deleteLike(new Preference(userId, foodId));
    }

    public boolean deleteHateFood(String userId, int foodId) throws Exception {
        return preferenceDAO.deleteHate(new Preference(userId, foodId));
    }
}
