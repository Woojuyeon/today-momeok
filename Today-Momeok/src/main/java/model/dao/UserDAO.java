package model.dao;

import java.util.function.Function;
import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import model.domain.User;
import model.mapper.UserMapper;
import model.util.MyBatisSessions;

public class UserDAO {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserDAO.class);

    public User createUser(User user) {
        write(mapper -> mapper.createUser(user));
        return user;
    }

    public User login(String userId, String password) {
        return read(mapper -> mapper.login(userId, password));
    }

    public User updateUser(String userId, User user) {
        write(mapper -> mapper.updateUser(userId, user));
        return user;
    }

    public User findById(String userId) {
        return read(mapper -> mapper.findById(userId));
    }

    public List<User> findProfilesByIds(List<String> userIds) {
        if (userIds == null || userIds.isEmpty()) {
            return List.of();
        }
        try {
            return MyBatisSessions.read(UserMapper.class, mapper -> mapper.findProfilesByIds(userIds));
        } catch (PersistenceException e) {
            LOGGER.warn("프로필 목록 조회 실패", e);
            return List.of();
        }
    }

    private User read(Function<UserMapper, User> query) {
        try {
            return MyBatisSessions.read(UserMapper.class, query);
        } catch (PersistenceException e) {
            LOGGER.warn("사용자 조회 실패", e);
            return null;
        }
    }

    private void write(Function<UserMapper, Integer> operation) {
        try {
            MyBatisSessions.write(UserMapper.class, operation);
        } catch (PersistenceException e) {
            LOGGER.warn("사용자 정보 저장 실패", e);
        }
    }
}
