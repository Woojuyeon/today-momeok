package model.service;

import model.domain.Group;
import model.domain.User;

// zeka: 그룹 즐겨찾기에 조회에 필요한 추가 import
import java.util.List;
import model.dao.GroupDAO;
import model.dto.GroupDTO;

public class GroupManager {
    private static final int DEFAULT_FILTER_DAYS = 3;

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
    }
}
