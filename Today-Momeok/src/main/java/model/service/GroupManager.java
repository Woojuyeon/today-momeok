package model.service;

import model.dao.UserDAO;
import model.domain.Group;
import model.domain.User;
import model.dto.UserDTO;

// zeka: 그룹 즐겨찾기에 조회에 필요한 추가 import
import java.util.List;
import model.dao.GroupDAO;
import model.dto.GroupDTO;

public class GroupManager {
    private static final int DEFAULT_FILTER_DAYS = 3;
    private final UserDAO userDAO;

    public GroupManager() {
        this(new UserDAO());
    }

    GroupManager(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    public UserDTO findMemberById(String userId) {
        return userDAO.findById(userId);
    }

    public Group createGroup(String userId, String userName) {
        User member = new User();
        member.setUserId(userId);
        member.setName(userName);

        Group group = new Group();
        group.addMember(member);
        group.setFilterDays(DEFAULT_FILTER_DAYS);
        return group;
    }
    
    // zeka: 사용자별 그룹 즐겨찾기 목록 조회
    public List<GroupDTO> findFavoriteGroups(String userId) {
        GroupDAO groupDAO = new GroupDAO();

        List<GroupDTO> favoriteGroups = groupDAO.findFavoriteGroups(userId);

        for (GroupDTO group : favoriteGroups) {
            group.setMembers(
                groupDAO.getAllMembers(group.getGroupId())
            );
        }

        return favoriteGroups;

    public boolean addMember(Group group, User member) {
        for (User existing : group.getMembers()) {
            if (existing.getUserId().equals(member.getUserId())) {
                return false;
            }
        }
        group.addMember(member);
        return true;
    }
}
