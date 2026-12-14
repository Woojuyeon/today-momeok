package model.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import model.domain.FoodLog;
import model.domain.Group;
import model.domain.User;
import model.mapper.FoodLogMapper;
import model.mapper.GroupMapper;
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

    public int createLog(String userId, Date date, Group group, int foodId) {
        Date eatenDate = date != null ? date : new Date();
        try {
            return MyBatisSessions.writeSession(session -> {
                GroupMapper groups = session.getMapper(GroupMapper.class);
                int groupId = groups.nextGroupId();
                groups.insertGroup(groupId, group.isFilterFoodLog() ? 1 : 0, group.getFilterDays());
                for (User member : group.getMembers()) {
                    groups.insertMember(groupId, member.getUserId(), 0);
                }
                return session.getMapper(FoodLogMapper.class).createLog(userId, eatenDate, groupId, foodId);
            });
        } catch (PersistenceException e) {
            LOGGER.warn("식사 이력 등록 실패", e);
            return -1;
        }
    }
}
