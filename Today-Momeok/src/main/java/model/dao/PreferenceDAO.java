package model.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.domain.Food;
import model.domain.Preference;
import model.util.JDBCUtil;

public class PreferenceDAO {
    public List<Food> findLikes(String userId) {
        return findFoods("like_food", "like_created_at", userId);
    }

    public List<Food> findHates(String userId) {
        return findFoods("hate_food", "hate_created_at", userId);
    }

    public boolean addLike(Preference preference) throws Exception {
        return add("like_food", preference);
    }

    public boolean addHate(Preference preference) throws Exception {
        return add("hate_food", preference);
    }

    public boolean deleteLike(Preference preference) throws Exception {
        return delete("like_food", preference);
    }

    public boolean deleteHate(Preference preference) throws Exception {
        return delete("hate_food", preference);
    }

    private List<Food> findFoods(String table, String createdAtColumn, String userId) {
        String sql = "SELECT f.food_id, f.food_name, f.food_category, f.food_calories,"
                + " f.food_image, f.food_image_ext"
                + " FROM food f JOIN " + table + " p ON f.food_id = p.food_id"
                + " WHERE p.user_id = ? AND f.is_deleted = 0"
                + " ORDER BY p." + createdAtColumn + " DESC NULLS LAST, f.food_id";
        JDBCUtil jdbc = new JDBCUtil(sql, new Object[] {userId});

        try {
            ResultSet rows = jdbc.executeQuery();
            if (rows == null) {
                throw new IllegalStateException("Could not load food preferences.");
            }

            List<Food> foods = new ArrayList<>();
            while (rows.next()) {
                foods.add(new Food(rows.getInt("food_id"), rows.getString("food_name"),
                        rows.getString("food_category"), rows.getInt("food_calories"),
                        rows.getBytes("food_image"), rows.getString("food_image_ext")));
            }
            return foods;
        } catch (SQLException e) {
            throw new IllegalStateException("Could not read food preferences.", e);
        } finally {
            jdbc.close();
        }
    }

    private boolean add(String table, Preference preference) throws Exception {
        String sql = "INSERT INTO " + table + " (user_id, food_id)"
                + " SELECT ?, food_id FROM food WHERE food_id = ? AND is_deleted = 0";

        try {
            return executeUpdate(sql, preference);
        } catch (SQLException e) {
            if (e.getErrorCode() == 1) { // Oracle ORA-00001: duplicate user and food
                return false;
            }
            throw e;
        }
    }

    private boolean delete(String table, Preference preference) throws Exception {
        return executeUpdate("DELETE FROM " + table + " WHERE user_id = ? AND food_id = ?", preference);
    }

    private boolean executeUpdate(String sql, Preference preference) throws Exception {
        JDBCUtil jdbc = new JDBCUtil(sql, new Object[] {preference.getUserId(), preference.getFoodId()});
        try {
            int affectedRows = jdbc.executeUpdate();
            jdbc.commit();
            return affectedRows > 0;
        } finally {
            jdbc.close();
        }
    }
}
