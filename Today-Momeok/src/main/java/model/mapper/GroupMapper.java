package model.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import model.domain.Group;
import model.domain.User;

public interface GroupMapper {
    int nextGroupId();

    int insertGroup(@Param("groupId") int groupId, @Param("useFoodLog") int useFoodLog,
            @Param("filterDays") int filterDays);

    int insertMember(@Param("groupId") int groupId, @Param("userId") String userId,
            @Param("favorite") int favorite);

    Group findGroupById(@Param("groupId") int groupId);

    List<Group> findGroupsByUserId(@Param("userId") String userId);

    List<Group> findFavoriteGroups(@Param("userId") String userId);

    List<User> getAllMembers(@Param("groupId") int groupId);

    int updateFavoriteGroup(@Param("groupId") int groupId, @Param("userId") String userId,
            @Param("favorite") int favorite);

    int clearFavoriteGroup(@Param("groupId") Integer groupId, @Param("userId") String userId);
}
