
package model.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.domain.Food;
import model.util.JDBCUtil;

public class FoodDAO {
    
    
 // 전체 음식 조회
 // 전체 음식 조회
    public List<Food> searchAllFoods() {
        List<Food> foodList = new ArrayList<>();

        String query = "SELECT food_id, food_name, food_category, food_calories, food_image, food_image_ext "
                + "FROM food "
                + "WHERE is_deleted = 0 "
                + "ORDER BY food_name";

        JDBCUtil jdbcUtil = new JDBCUtil();

        try {
            jdbcUtil.setSqlAndParameters(query, new Object[] {});
            ResultSet rs = jdbcUtil.executeQuery();

            while (rs.next()) {
                Food food = new Food();
                food.setFoodId(rs.getInt("food_id"));
                food.setFoodName(rs.getString("food_name"));
                food.setFoodCategory(rs.getString("food_category"));
                food.setFoodCalories(rs.getInt("food_calories"));
                food.setFoodImage(rs.getBytes("food_image"));
                food.setFoodImageExt(rs.getString("food_image_ext"));

                foodList.add(food);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            jdbcUtil.close();
        }

        return foodList;
    }

    // 음식 이름 검색
    public List<Food> searchFoodsByName(String foodName) {
        List<Food> foodList = new ArrayList<>();

        String query = "SELECT food_id, food_name, food_category, food_calories, food_image, food_image_ext "
                + "FROM food "
                + "WHERE food_name LIKE ? AND is_deleted = 0 "
                + "ORDER BY food_name";

        JDBCUtil jdbcUtil = new JDBCUtil();

        try {
            jdbcUtil.setSqlAndParameters(query, new Object[]{"%" + foodName + "%"});
            ResultSet rs = jdbcUtil.executeQuery();

            while (rs.next()) {
                Food food = new Food();
                food.setFoodId(rs.getInt("food_id"));
                food.setFoodName(rs.getString("food_name"));
                food.setFoodCategory(rs.getString("food_category"));
                food.setFoodCalories(rs.getInt("food_calories"));
                food.setFoodImage(rs.getBytes("food_image"));
                food.setFoodImageExt(rs.getString("food_image_ext"));

                foodList.add(food);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            jdbcUtil.close();
        }

        return foodList;
    }

    // 카테고리별 음식 검색
 // 카테고리별 음식 검색
    public List<Food> searchFoodsByCategory(String foodCategory) {
        List<Food> foodList = new ArrayList<>();

        String query = "SELECT food_id, food_name, food_category, food_calories, food_image, food_image_ext "
                + "FROM food "
                + "WHERE food_category = ? AND is_deleted = 0 "
                + "ORDER BY food_name";

        JDBCUtil jdbcUtil = new JDBCUtil();

        try {
            jdbcUtil.setSqlAndParameters(query, new Object[] { foodCategory });

            ResultSet rs = jdbcUtil.executeQuery();

            while (rs.next()) {
                Food food = new Food();

                food.setFoodId(rs.getInt("food_id"));
                food.setFoodName(rs.getString("food_name"));
                food.setFoodCategory(rs.getString("food_category"));
                food.setFoodCalories(rs.getInt("food_calories"));
                food.setFoodImage(rs.getBytes("food_image"));
                food.setFoodImageExt(rs.getString("food_image_ext"));

                foodList.add(food);
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            jdbcUtil.close();
        }

        return foodList;
    }

 // 음식 ID로 상세 조회
    public Food findById(int foodId) {
        Food food = null;

        String query = "SELECT food_id, food_name, food_category, "
                + "food_calories, food_image, food_image_ext "
                + "FROM food "
                + "WHERE food_id = ? AND is_deleted = 0";

        JDBCUtil jdbcUtil = new JDBCUtil();

        try {
            jdbcUtil.setSqlAndParameters(query, new Object[] { foodId });

            ResultSet rs = jdbcUtil.executeQuery();

            if (rs.next()) {
                food = new Food();

                food.setFoodId(rs.getInt("food_id"));
                food.setFoodName(rs.getString("food_name"));
                food.setFoodCategory(rs.getString("food_category"));
                food.setFoodCalories(rs.getInt("food_calories"));
                food.setFoodImage(rs.getBytes("food_image"));
                food.setFoodImageExt(rs.getString("food_image_ext"));
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            jdbcUtil.close();
        }

        return food;
    }
    
    // 음식명 중복 여부 확인
    public boolean existsFoodName(String foodName) {
        boolean exists = false;

        String query = "SELECT COUNT(*) FROM food "
                + "WHERE food_name = ? AND is_deleted = 0";

        JDBCUtil jdbcUtil = new JDBCUtil();

        try {
            jdbcUtil.setSqlAndParameters(query,
                    new Object[] { foodName });

            ResultSet rs = jdbcUtil.executeQuery();

            if (rs.next()) {
                exists = rs.getInt(1) > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            jdbcUtil.close();
        }

        return exists;
    }

 // 음식 추가
    public Food insertFood(Food food) throws SQLException {
        String query = "INSERT INTO food "
                + "(food_id, food_name, food_category, food_calories, food_image, food_image_ext) "
                + "VALUES (food_id_sequence.NEXTVAL, ?, ?, ?, ?, ?)";

        Object[] param = new Object[] {
            food.getFoodName(),
            food.getFoodCategory(),
            food.getFoodCalories(),
            food.getFoodImage(),
            food.getFoodImageExt()
        };

        executeWrite(query, param);

        return food;
    }

 // 음식 정보 수정
    public Food updateFood(Food food) throws SQLException {
        String query = "UPDATE food "
                + "SET food_name = ?, food_category = ?, "
                + "food_calories = ?, food_image = ?, food_image_ext = ? "
                + "WHERE food_id = ? AND is_deleted = 0";

        Object[] param = new Object[] {
            food.getFoodName(),
            food.getFoodCategory(),
            food.getFoodCalories(),
            food.getFoodImage(),
            food.getFoodImageExt(),
            food.getFoodId()
        };

        executeWrite(query, param);

        return food;
    }

    // 음식 삭제 (soft delete)
    public int deleteFood(int foodId) throws SQLException {
        String query = "UPDATE food "
                + "SET is_deleted = 1 "
                + "WHERE food_id = ?";

        Object[] param = new Object[] { foodId };

        return executeWrite(query, param);
    }

    // DML 공통 처리
    private int executeWrite(String sql, Object[] param) throws SQLException {
        JDBCUtil jdbcUtil = new JDBCUtil();

        try {
            jdbcUtil.setSqlAndParameters(sql, param);

            int result = jdbcUtil.executeUpdate();

            jdbcUtil.commit();

            return result;

        } catch (SQLException e) {
            jdbcUtil.rollback();
            throw e;

        } catch (Exception e) {
            jdbcUtil.rollback();
            throw new SQLException(e);

        } finally {
            jdbcUtil.close();
        }
    }
}
