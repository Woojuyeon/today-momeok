package model.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.ibatis.exceptions.PersistenceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import model.domain.Group;
import model.domain.User;
import model.mapper.GroupMapper;
import model.util.MyBatisSessions;

public class GroupDAO {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupDAO.class);

    public Group createGroup(Group group, String userId) {
        try {
            MyBatisSessions.write(GroupMapper.class, mapper -> insertGroup(mapper, group, null));
        } catch (RuntimeException e) {
            LOGGER.warn("그룹 생성 실패", e);
        }
        return group;
    }

    public Group findGroupById(int groupId) {
        return read(mapper -> mapper.findGroupById(groupId), null);
    }

    public List<Group> findgroupsById(String userId) {
        return read(mapper -> mapper.findGroupsByUserId(userId), new ArrayList<>());
    }

    public List<Group> findFavoriteGroups(String userId) {
        return MyBatisSessions.read(GroupMapper.class, mapper -> mapper.findFavoriteGroups(userId));
    }

    public List<User> getAllMembers(int groupId) {
        return MyBatisSessions.read(GroupMapper.class, mapper -> mapper.getAllMembers(groupId));
    }

    public Group addMember(Group group, String userId) {
        try {
            MyBatisSessions.write(GroupMapper.class,
                    mapper -> mapper.insertMember(group.getGroupId(), userId, 0));
            return group;
        } catch (PersistenceException e) {
            LOGGER.warn("그룹 구성원 추가 실패", e);
            return null;
        }
    }

    public boolean updateFavoriteGroup(Group group, String userId, boolean favorite) {
        try {
            MyBatisSessions.write(GroupMapper.class,
                    mapper -> mapper.updateFavoriteGroup(group.getGroupId(), userId, favorite ? 1 : 0));
            return true;
        } catch (PersistenceException e) {
            LOGGER.warn("그룹 즐겨찾기 변경 실패", e);
            return false;
        }
    }

    public boolean deleteFavoriteGroup(Group group, String userId) {
        return updateFavoriteGroup(group, userId, false);
    }

    public Group createFavoriteGroup(Group group, String userId) {
        // 중복 확인과 저장을 같은 세션에서 수행한다. 조회 실패 시 저장하지 않는다.
        Integer groupId = MyBatisSessions.write(GroupMapper.class, mapper -> {
            if (findSameFavoriteGroup(mapper, group, userId) != null) {
                return null;
            }
            return insertFavoriteGroup(mapper, group, userId);
        });
        if (groupId == null) {
            return null;
        }
        group.setGroupId(groupId);
        return group;
    }

    public Group findSameFavoriteGroup(Group targetGroup, String userId) {
        return read(mapper -> findSameFavoriteGroup(mapper, targetGroup, userId), null);
    }

    private Group findSameFavoriteGroup(GroupMapper mapper, Group targetGroup, String userId) {
        List<Group> favoriteGroups = mapper.findFavoriteGroups(userId);
        Set<String> targetMemberIds = memberIds(targetGroup.getMembers());
        for (Group group : favoriteGroups) {
            if (group.getGroupId() == targetGroup.getGroupId()) {
                continue;
            }

            List<User> members = mapper.getAllMembers(group.getGroupId());
            if (targetMemberIds.equals(memberIds(members))) {
                group.setMembers(members);
                return group;
            }
        }
        return null;
    }

    public boolean deleteFavoriteGroups(List<Integer> groupIds, String userId) {
        if (groupIds == null || groupIds.isEmpty()) {
            return true;
        }

        try {
            return MyBatisSessions.write(GroupMapper.class, mapper -> {
                for (Integer groupId : groupIds) {
                    if (mapper.clearFavoriteGroup(groupId, userId) != 1) {
                        throw new PersistenceException("삭제할 즐겨찾기 그룹이 없습니다.");
                    }
                }
                return true;
            });
        } catch (PersistenceException e) {
            LOGGER.warn("그룹 즐겨찾기 일괄 해제 실패", e);
            return false;
        }
    }

    public Group editFavoriteGroup(int oldGroupId, Group group, String userId) {
        try {
            Integer newGroupId = MyBatisSessions.write(GroupMapper.class, mapper -> {
                if (findSameFavoriteGroup(mapper, group, userId) != null) {
                    return null;
                }
                if (mapper.clearFavoriteGroup(oldGroupId, userId) != 1) {
                    throw new IllegalArgumentException("편집할 즐겨찾기 그룹이 없습니다.");
                }
                return insertFavoriteGroup(mapper, group, userId);
            });
            if (newGroupId == null) {
                return null;
            }
            group.setGroupId(newGroupId);
            return group;
        } catch (RuntimeException e) {
            LOGGER.warn("즐겨찾기 그룹 편집 실패", e);
            return null;
        }
    }

    private int insertFavoriteGroup(GroupMapper mapper, Group group, String userId) {
        if (userId == null || group.getMembers().stream().noneMatch(member -> userId.equals(member.getUserId()))) {
            throw new IllegalArgumentException("로그인 사용자가 포함되지 않은 그룹");
        }
        return insertGroup(mapper, group, userId);
    }

    private int insertGroup(GroupMapper mapper, Group group, String favoriteUserId) {
        int groupId = mapper.nextGroupId();
        mapper.insertGroup(groupId, group.isFilterFoodLog() ? 1 : 0, group.getFilterDays());

        for (User member : group.getMembers()) {
            String memberId = member.getUserId();
            int favorite = favoriteUserId != null && favoriteUserId.equals(memberId) ? 1 : 0;
            mapper.insertMember(groupId, memberId, favorite);
        }
        return groupId;
    }

    private Set<String> memberIds(List<User> members) {
        return members.stream().map(User::getUserId).collect(Collectors.toSet());
    }

    private <T> T read(Function<GroupMapper, T> query, T fallback) {
        try {
            return MyBatisSessions.read(GroupMapper.class, query);
        } catch (PersistenceException e) {
            LOGGER.warn("그룹 조회 실패", e);
            return fallback;
        }
    }
}
