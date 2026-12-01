package model.dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

import model.domain.Group;
import model.domain.User;
import model.util.JDBCUtil;

public class GroupDAO {
	private JDBCUtil jdbcUtil = null;
	
	public GroupDAO() {
		jdbcUtil = new JDBCUtil();// JDBCUtil 객체 생성
	}
	
	//그룹 즐겨찾기 생성
	public Group createGroup(Group group, String userId) {
		
	    StringBuffer query = new StringBuffer();
        query.append("SELECT group_id_sequence.NEXTVAL ");
        query.append("AS group_id FROM dual");
        
        jdbcUtil.setSqlAndParameters(query.toString(), null);
		
		
		try {
            ResultSet rs = null;
            rs = jdbcUtil.executeQuery();
            int groupId = 0;
            if (rs.next()) {
                groupId = rs.getInt("group_id");
            }
            
            query = new StringBuffer();
            query.append("INSERT INTO groups ");
            query.append("(group_id, do_use_food_log, filter_days) ");
            query.append("VALUES (?, ?, ?)");
            
            Object[] param = new Object[] {groupId, group.isFilterFoodLog() ? 1 : 0, group.getFilterDays()};
            
            jdbcUtil.setSqlAndParameters(query.toString(), param);
            jdbcUtil.executeUpdate();
            
            query = new StringBuffer();
            query.append("INSERT INTO group_member ");
            query.append("(groups_group_id, is_favorite_group, users_user_id) ");
            query.append("VALUES (?, 0, ?)");
            
            if (group.getMembers() != null) {
                for (int i = 0; i < group.getMembers().size(); i++) {
                    param = new Object[] {groupId, group.getMembers().get(i).getUserId()};
                    
                    jdbcUtil.setSqlAndParameters(query.toString(), param);
                    jdbcUtil.executeUpdate();
                }
            }
                      
                        
            jdbcUtil.commit();
                      
            return group;
            
        }catch(Exception e) {
            e.printStackTrace();
            jdbcUtil.rollback();
           
        }finally {
            jdbcUtil.close();
        }
		
		return group;
	}
	
	//그룹 조회
	public Group findGroupById(int groupId) {
		
		StringBuffer query = new StringBuffer();
		query.append("SELECT group_id, do_use_food_log, filter_days ");
		query.append("FROM groups ");
		query.append("WHERE group_id = ?");
		
		Object[] param = new Object[] {groupId};
		
		jdbcUtil.setSqlAndParameters(query.toString(), param);
		
		try {
            ResultSet rs = null;
            rs = jdbcUtil.executeQuery();
            
            if (rs.next()) {
                Group group = new Group();
                group.setGroupId(rs.getInt("group_id"));
                group.setFilterFoodLog(rs.getInt("do_use_food_log") == 1);
            	group.setFilterDays(rs.getInt("filter_days"));
            	return group;
            }
		}catch(Exception e) {
            e.printStackTrace();
            jdbcUtil.rollback();
           
        }finally {
            jdbcUtil.close();
        }
		return null;
	}
	
	// id로 그룹찾기
	public List<Group> findgroupsById(String userId) {
		List<Group> groupList = new ArrayList<Group>();
		StringBuffer query = new StringBuffer();
		query.append("SELECT g.group_id, g.do_use_food_log, g.filter_days ");
        query.append("FROM groups g JOIN group_member gm ON g.group_id = gm.groups_group_id ");
        query.append("WHERE gm.users_user_id = ?");
		
		Object[] param = new Object[] {userId};
		
		jdbcUtil.setSqlAndParameters(query.toString(), param);
		
		try {
			Group group;
            ResultSet rs = null;
            rs = jdbcUtil.executeQuery();
            
            while (rs.next()) {
            	group = new Group();
            	group.setGroupId(rs.getInt("group_id"));
                group.setFilterFoodLog(rs.getInt("do_use_food_log") == 1);
            	group.setFilterDays(rs.getInt("filter_days"));
            	groupList.add(group);
            }
            
            return groupList;
        }catch(Exception e) {
            e.printStackTrace();
            jdbcUtil.rollback();
           
        }finally {
            jdbcUtil.close();
        }
		return groupList;	// 빈 리스트 반환
	}
	
	
	
	// zeka: 사용자 ID로 즐겨찾기 그룹 목록 조회
	public List<Group> findFavoriteGroups(String userId) {
	    List<Group> groupList = new ArrayList<Group>();

	    StringBuffer query = new StringBuffer();
	    query.append("SELECT g.group_id, g.do_use_food_log, g.filter_days ");
	    query.append("FROM groups g JOIN group_member gm ");
	    query.append("ON g.group_id = gm.groups_group_id ");
	    query.append("WHERE gm.users_user_id = ? ");
	    query.append("AND gm.is_favorite_group = 1");

	    Object[] param = new Object[] {userId};

	    jdbcUtil.setSqlAndParameters(query.toString(), param);

	    try {
	        ResultSet rs = jdbcUtil.executeQuery();

	        while (rs.next()) {
	            Group group = new Group();

	            group.setGroupId(rs.getInt("group_id"));
	            group.setFilterFoodLog(
	                rs.getInt("do_use_food_log") == 1);
	            group.setFilterDays(rs.getInt("filter_days"));

	            groupList.add(group);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        jdbcUtil.rollback();

	    } finally {
	        jdbcUtil.close();
	    }

	    return groupList;
	}
	
	
	
	// 멤버 리스트
	public List<User> getAllMembers(int groupId) {
		List<User> userList = new ArrayList<User>();
		StringBuffer query = new StringBuffer();
		query.append("SELECT u.user_id, u.user_name ");
		query.append("FROM users u JOIN group_member gm ON u.user_id = gm.users_user_id ");
		query.append("WHERE gm.groups_group_id = ?");
		
		Object[] param = new Object[] {groupId};
		
		jdbcUtil.setSqlAndParameters(query.toString(), param);
		
		try {
			User user;
            ResultSet rs = null;
            rs = jdbcUtil.executeQuery();
            
            while (rs.next()) {
            	user = new User();
            	user.setUserId(rs.getString("user_id"));
                user.setUserName(rs.getString("user_name"));
                userList.add(user);
            }
            
            return userList;
        }catch(Exception e) {
            e.printStackTrace();
            jdbcUtil.rollback();
           
        }finally {
            jdbcUtil.close();
        }
		return userList;
	}
	
	// 멤버 추가
	public Group addMember(Group group, String userId) {
		StringBuffer query = new StringBuffer();
		query.append("INSERT INTO group_member ");
		query.append("(groups_group_id, is_favorite_group, users_user_id) "
				+ "VALUES (?, 0, ?)");
		
		Object[] param = new Object[] {group.getGroupId(), userId};
		
		jdbcUtil.setSqlAndParameters(query.toString(), param);
		try {
            jdbcUtil.executeUpdate();
            
            jdbcUtil.commit();
            
            return group;
        }catch(Exception e) {
            e.printStackTrace();
            jdbcUtil.rollback();
           
        }finally {
            jdbcUtil.close();
        }
		return null;
	}
	
	//그룹 즐겨찾기 설정/해제
	// favorite: true -> is_favorite_group = 1, false -> 0
	//즐겨찾기 삭제할 때 사용하려고 이름 바꿨음
	public boolean updateFavoriteGroup(Group group, String userId, boolean favorite) {
		StringBuffer query = new StringBuffer();
		query.append("UPDATE group_member SET is_favorite_group = ? ");
		query.append("WHERE groups_group_id = ? AND users_user_id = ?");
		Object[] param = new Object[] { favorite ? 1 : 0, group.getGroupId(), userId };
		
		jdbcUtil.setSqlAndParameters(query.toString(), param);
		try {
            jdbcUtil.executeUpdate();
            
            jdbcUtil.commit();
            
            return true;
        }catch(Exception e) {
            e.printStackTrace();
            jdbcUtil.rollback();
           
        }finally {
            jdbcUtil.close();
        }
		return false;
	}
	
	// 그룹 즐겨찾기 삭제 - is_favorite_group = 0
	public boolean deleteFavoriteGroup(Group group, String userId) {
	    return updateFavoriteGroup(group, userId, false);
	}
	
	// 즐겨찾기 그룹 생성 (!= 그룹 생성)
	//=> 즐겨찾기 그룹 생성 시 현재 로그인된 유저의 즐겨찾기 설정 값(boolean)만 1로 하기 위함
	// 즐겨찾기 그룹 생성
	public Group createFavoriteGroup(Group group, String userId) {
	    try {
	        int groupId = insertFavoriteGroup(group, userId);

	        jdbcUtil.commit();

	        group.setGroupId(groupId);
	        return group;

	    } catch (Exception e) {
	        e.printStackTrace();
	        jdbcUtil.rollback();

	    } finally {
	        jdbcUtil.close();
	    }

	    return null;
	}

	// 즐겨찾기 그룹 INSERT 공통 메서드
	private int insertFavoriteGroup(Group group, String userId)
	        throws Exception {

	    StringBuffer query = new StringBuffer();

	    query.append("SELECT group_id_sequence.NEXTVAL ");
	    query.append("AS group_id FROM dual");

	    jdbcUtil.setSqlAndParameters(query.toString(), null);

	    ResultSet rs = jdbcUtil.executeQuery();

	    if (rs == null || !rs.next()) {
	        throw new Exception("그룹 ID 생성 실패");
	    }

	    int groupId = rs.getInt("group_id");

	    // groups 테이블에 그룹 생성
	    query = new StringBuffer();

	    query.append("INSERT INTO groups ");
	    query.append("(group_id, do_use_food_log, filter_days) ");
	    query.append("VALUES (?, ?, ?)");

	    Object[] param = new Object[] {
	        groupId,
	        group.isFilterFoodLog() ? 1 : 0,
	        group.getFilterDays()
	    };

	    jdbcUtil.setSqlAndParameters(query.toString(), param);
	    jdbcUtil.executeUpdate();

	    // group_member 테이블에 구성원 추가
	    query = new StringBuffer();

	    query.append("INSERT INTO group_member ");
	    query.append("(groups_group_id, is_favorite_group, ");
	    query.append("users_user_id) ");
	    query.append("VALUES (?, ?, ?)");

	    boolean containsCurrentUser = false;

	    for (User member : group.getMembers()) {

	        boolean isCurrentUser =
	            userId.equals(member.getUserId());

	        if (isCurrentUser) {
	            containsCurrentUser = true;
	        }

	        param = new Object[] {
	            groupId,
	            isCurrentUser ? 1 : 0,
	            member.getUserId()
	        };

	        jdbcUtil.setSqlAndParameters(
	            query.toString(), param
	        );

	        jdbcUtil.executeUpdate();
	    }

	    if (!containsCurrentUser) {
	        throw new Exception("로그인 사용자가 포함되지 않은 그룹");
	    }

	    return groupId;
	}
	
	// 동일한 구성의 즐겨찾기 그룹 조회 => 즐겨찾기 그룹 생성 시 이미 있는지 없는지 확인하기 위함
	public Group findSameFavoriteGroup(
	        Group targetGroup, String userId) {

	    List<Group> favoriteGroups =
	        findFavoriteGroups(userId);

	    Set<String> targetMemberIds = new HashSet<>();

	    for (User member : targetGroup.getMembers()) {
	        targetMemberIds.add(member.getUserId());
	    }

	    for (Group group : favoriteGroups) {

	        // 편집 중인 자기 자신의 그룹은 비교에서 제외
	        if (group.getGroupId() == targetGroup.getGroupId()) {
	            continue;
	        }

	        List<User> members =
	            getAllMembers(group.getGroupId());

	        Set<String> memberIds = new HashSet<>();

	        for (User member : members) {
	            memberIds.add(member.getUserId());
	        }

	        if (targetMemberIds.equals(memberIds)) {

	            group.setMembers(members);

	            return group;
	        }
	    }

	    return null;
	}
	
	// 삭제 예정인 즐겨찾기 그룹 일괄 해제
	// deleteFavoriteGroup()은 그룹 하나를 삭제할 때마다 commit을 실행
	// => 저장하기를 누르면 일괄 삭제되는 형태로 변경
	public boolean deleteFavoriteGroups(
	        List<Integer> groupIds, String userId) {

	    if (groupIds == null || groupIds.isEmpty()) {
	        return true;
	    }

	    StringBuffer query = new StringBuffer();

	    query.append("UPDATE group_member ");
	    query.append("SET is_favorite_group = 0 ");
	    query.append("WHERE groups_group_id = ? ");
	    query.append("AND users_user_id = ? ");
	    query.append("AND is_favorite_group = 1");

	    try {

	        for (Integer groupId : groupIds) {

	            Object[] param = new Object[] {
	                groupId,
	                userId
	            };

	            jdbcUtil.setSqlAndParameters(
	                query.toString(), param
	            );

	            jdbcUtil.executeUpdate();
	        }

	        jdbcUtil.commit();

	        return true;

	    } catch (Exception e) {

	        e.printStackTrace();
	        jdbcUtil.rollback();

	    } finally {

	        jdbcUtil.close();
	    }

	    return false;
	}
	
	// 즐겨찾기 그룹 편집
	// 변경 없으면 유지, 변경 있으면 기존 즐겨찾기 해제 & 새로운 그룹(groupId) 생성 후 즐겨찾기 설정
	public Group editFavoriteGroup(int oldGroupId, Group group, String userId) {
	    try {
	        // 기존 그룹의 즐겨찾기 해제
	        StringBuffer query = new StringBuffer();

	        query.append("UPDATE group_member ");
	        query.append("SET is_favorite_group = 0 ");
	        query.append("WHERE groups_group_id = ? ");
	        query.append("AND users_user_id = ? ");
	        query.append("AND is_favorite_group = 1");

	        Object[] param = new Object[] {
	            oldGroupId,
	            userId
	        };

	        jdbcUtil.setSqlAndParameters(
	            query.toString(), param
	        );

	        int result = jdbcUtil.executeUpdate();

	        if (result != 1) {
	            throw new Exception("편집할 즐겨찾기 그룹이 없습니다.");
	        }

	        // 새로운 즐겨찾기 그룹 생성
	        int newGroupId = insertFavoriteGroup(group, userId);

	        // 두 작업 모두 성공하면 DB 반영
	        jdbcUtil.commit();

	        group.setGroupId(newGroupId);

	        return group;

	    } catch (Exception e) {
	        e.printStackTrace();
	        jdbcUtil.rollback();

	    } finally {
	        jdbcUtil.close();
	    }

	    return null;
	}
}
