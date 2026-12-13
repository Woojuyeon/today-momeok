package model.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import model.domain.User;

public interface UserMapper {
    int createUser(User user);

    User login(@Param("userId") String userId, @Param("password") String password);

    int updateUser(@Param("userId") String userId, @Param("user") User user);

    User findById(@Param("userId") String userId);

    List<User> findProfilesByIds(@Param("userIds") List<String> userIds);
}
