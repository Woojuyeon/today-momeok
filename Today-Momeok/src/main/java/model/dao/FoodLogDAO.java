package model.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import model.domain.FoodLog;
import model.mapper.FoodLogMapper;
import model.util.MyBatisSessions;

public class FoodLogDAO {
    private static final Logger LOGGER = LoggerFactory.getLogger(FoodLogDAO.class);

    public List<FoodLog> getFoodLog(String userId) {
        try {
            return MyBatisSessions.read(FoodLogMapper.class, mapper -> mapper.getFoodLog(userId));
        } catch (PersistenceException e) {
            LOGGER.warn("식사 이력 조회 실패", e);
            return new ArrayList<>();
        }
    }

    public int createLog(String userId, Date date, int groupId, int foodId) {
        Date eatenDate = date != null ? date : new Date();
        try {
            return MyBatisSessions.write(FoodLogMapper.class,
                    mapper -> mapper.createLog(userId, eatenDate, groupId, foodId));
        } catch (PersistenceException e) {
            LOGGER.warn("식사 이력 등록 실패", e);
            return -1;
        }
    }
}
