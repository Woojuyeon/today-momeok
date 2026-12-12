package model.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.function.Function;

import org.apache.ibatis.exceptions.PersistenceException;

import model.domain.Food;
import model.mapper.PreferenceMapper;
import model.util.MyBatisSessions;

public class PreferenceDAO {
    public List<Food> findLikes(String userId) {
        return read(mapper -> mapper.findLikes(userId));
    }

    public List<Food> findHates(String userId) {
        return read(mapper -> mapper.findHates(userId));
    }

    public boolean addLike(String userId, int foodId) throws Exception {
        return addLikes(userId, List.of(foodId)) > 0;
    }

    public boolean addHate(String userId, int foodId) throws Exception {
        return addHates(userId, List.of(foodId)) > 0;
    }

    public int addLikes(String userId, List<Integer> foodIds) throws Exception {
        return add(userId, foodIds, PreferenceMapper::addLike);
    }

    public int addHates(String userId, List<Integer> foodIds) throws Exception {
        return add(userId, foodIds, PreferenceMapper::addHate);
    }

    public boolean deleteLike(String userId, int foodId) throws Exception {
        return write(mapper -> mapper.deleteLike(userId, foodId)) > 0;
    }

    public boolean deleteHate(String userId, int foodId) throws Exception {
        return write(mapper -> mapper.deleteHate(userId, foodId)) > 0;
    }

    private List<Food> read(Function<PreferenceMapper, List<Food>> query) {
        try {
            return MyBatisSessions.read(PreferenceMapper.class, query);
        } catch (PersistenceException e) {
            throw new IllegalStateException("Could not load food preferences.", e);
        }
    }

    private int add(String userId, List<Integer> foodIds, PreferenceInsert insert) throws SQLException {
        List<Integer> uniqueFoodIds = foodIds.stream().distinct().sorted().toList();
        return write(mapper -> {
            int added = 0;
            for (int foodId : uniqueFoodIds) {
                try {
                    added += insert.execute(mapper, userId, foodId);
                } catch (PersistenceException e) {
                    SQLException cause = MyBatisSessions.toSQLException(e);
                    // Oracle ORA-00001 또는 SQLSTATE 23505는 이미 등록된 사용자·음식 조합이다.
                    if (cause.getErrorCode() != 1 && !"23505".equals(cause.getSQLState())) {
                        throw e;
                    }
                }
            }
            return added;
        });
    }

    private int write(Function<PreferenceMapper, Integer> operation) throws SQLException {
        try {
            return MyBatisSessions.write(PreferenceMapper.class, operation);
        } catch (PersistenceException e) {
            throw MyBatisSessions.toSQLException(e);
        }
    }

    @FunctionalInterface
    private interface PreferenceInsert {
        int execute(PreferenceMapper mapper, String userId, int foodId);
    }
}
