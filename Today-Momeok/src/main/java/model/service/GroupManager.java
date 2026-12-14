package model.service;

import org.apache.ibatis.exceptions.PersistenceException;
import model.dao.UserDAO;
import model.domain.Group;
import model.domain.User;

// zeka: 그룹 즐겨찾기에 조회에 필요한 추가 import
import java.util.List;
import model.dao.GroupDAO;
import java.util.HashSet;
import java.util.Set;

public class GroupManager {
    private static final int DEFAULT_FILTER_DAYS = 3;
    private final UserDAO userDAO;

    public GroupManager() {
        this(new UserDAO());
    }

    GroupManager(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    public List<User> searchMembersById(String userId) {
        return userDAO.searchById(userId);
    }

    public User findMemberById(String userId) {
        return userDAO.findById(userId);
    }

    public Group createGroup(String userId, String userName) {
        User member = new User();
        member.setUserId(userId);
        member.setUserName(userName);

        Group group = new Group();
        group.addMember(member);
        group.setFilterDays(DEFAULT_FILTER_DAYS);
        return group;
    }
    
    // zeka: 사용자별 그룹 즐겨찾기 목록 조회
    public List<Group> findFavoriteGroups(String userId) throws FavoriteGroupLookupException {
        GroupDAO groupDAO = new GroupDAO();
        try {
            List<Group> favoriteGroups = groupDAO.findFavoriteGroups(userId);
            for (Group group : favoriteGroups) {
                group.setMembers(groupDAO.getAllMembers(group.getGroupId()));
            }
            return favoriteGroups;
        } catch (PersistenceException e) {
            throw new FavoriteGroupLookupException(e);
        }
    }

    public boolean addMember(Group group, User member) {
        for (User existing : group.getMembers()) {
            if (existing.getUserId().equals(member.getUserId())) {
                return false;
            }
        }
        group.addMember(member);
        return true;
    }
    

    // 특정 즐겨찾기 그룹 조회
    public Group findFavoriteGroup(int groupId, String userId) throws FavoriteGroupLookupException {

        List<Group> favoriteGroups = findFavoriteGroups(userId);

        for (Group group : favoriteGroups) {
            if (group.getGroupId() == groupId) {
                return group;
            }
        }

        return null;
    }
    
    // 그룹 구성원 제거
    public boolean removeMember(
            Group group, String memberId, String userId) {

        // 로그인한 사용자는 제거할 수 없음
        if (userId.equals(memberId)) {
            return false;
        }

        return group.removeMember(memberId);
    }
    
    // 그룹 구성원 유효성 검사
    private boolean isValidFavoriteGroup(Group group, String userId) {

        if (group == null || userId == null) {
            return false;
        }

        if (group.getMembers().size() < 2) {
            return false;
        }

        Set<String> memberIds = new HashSet<>();

        for (User member : group.getMembers()) {

            if (member == null || member.getUserId() == null) {
                return false;
            }

            // 중복 구성원 검사
            if (!memberIds.add(member.getUserId())) {
                return false;
            }
        }

        // 로그인 사용자가 포함되어 있는지 확인
        return memberIds.contains(userId);
    }
    
    // 그룹 구성원이 동일한지 검사
    private boolean hasSameMembers(Group group1, Group group2) {

        Set<String> memberIds1 = new HashSet<>();
        Set<String> memberIds2 = new HashSet<>();

        for (User member : group1.getMembers()) {
            memberIds1.add(member.getUserId());
        }

        for (User member : group2.getMembers()) {
            memberIds2.add(member.getUserId());
        }

        return memberIds1.equals(memberIds2);
    }
    
    // 동일한 즐겨찾기 그룹 존재 여부
    public boolean isDuplicateFavoriteGroup(Group group, String userId) {

        GroupDAO groupDAO = new GroupDAO();

        return groupDAO.findSameFavoriteGroup(group, userId) != null;
    }
    
    // 즐겨찾기 그룹 생성
    public Group createFavoriteGroup(Group group, String userId) throws FavoriteGroupCreationException {
        if (group != null && group.getMembers().size() < 2) {
            throw new FavoriteGroupCreationException("같이 먹을 사람을 한 명 이상 추가해 주세요.");
        }
        if (!isValidFavoriteGroup(group, userId)) {
            throw new FavoriteGroupCreationException("그룹 구성원을 확인해 주세요.");
        }

        group.setGroupId(0);
        GroupDAO groupDAO = new GroupDAO();
        try {
            Group saved = groupDAO.createFavoriteGroup(group, userId);
            if (saved == null) {
                throw new FavoriteGroupCreationException("이미 있는 그룹입니다.");
            }
            return saved;
        } catch (PersistenceException e) {
            throw new FavoriteGroupCreationException("그룹을 저장하지 못했습니다. 잠시 후 다시 시도해 주세요.", e);
        }
    }
    
    // 즐겨찾기 그룹 편집
    public Group editFavoriteGroup(int oldGroupId, Group group, String userId) throws FavoriteGroupLookupException {

        if (!isValidFavoriteGroup(group, userId)) {
            return null;
        }

        // 기존 즐겨찾기 그룹 조회
        Group oldGroup = findFavoriteGroup(oldGroupId, userId);

        if (oldGroup == null) {
            return null;
        }

        // 구성원이 변경되지 않았다면 기존 그룹 반환
        if (hasSameMembers(oldGroup, group)) {
            return oldGroup;
        }

        // 중복 검사 시 기존 그룹은 제외
        group.setGroupId(oldGroupId);

        // 기존 그룹의 필터 설정 유지
        group.setFilterFoodLog(oldGroup.isFilterFoodLog());
        group.setFilterDays(oldGroup.getFilterDays());

        GroupDAO groupDAO = new GroupDAO();

        return groupDAO.editFavoriteGroup(
            oldGroupId, group, userId
        );
    }
    
    // 즐겨찾기 그룹 일괄 삭제
    public boolean deleteFavoriteGroups(List<Integer> groupIds, String userId) {

        if (userId == null) {
            return false;
        }

        if (groupIds == null || groupIds.isEmpty()) {
            return true;
        }

        GroupDAO groupDAO = new GroupDAO();

        return groupDAO.deleteFavoriteGroups(groupIds, userId);
    }
}
