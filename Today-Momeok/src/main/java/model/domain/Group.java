package model.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Group implements Serializable {
    private static final long serialVersionUID = 1L;
    private int groupId;
    private final List<User> members = new ArrayList<>();
    private final List<Guest> guestMembers = new ArrayList<>();
    private boolean filterFoodLog;
    private int filterDays;

    public int getGroupId() {
        return groupId;
    }

    public void setGroupId(int groupId) {
        this.groupId = groupId;
    }

    public List<User> getMembers() {
        return members;
    }

    public boolean addMember(User member) {
        return members.add(member);
    }
    public void setMembers(List<User> members) {
    	List<User> copy = new ArrayList<>(members);
        this.members.clear();
        this.members.addAll(copy);
    }
    
    // zeka: 그룹 구성원 제거
    public boolean removeMember(String userId) {
        return members.removeIf(
            member -> member.getUserId().equals(userId)
        );
    }
    
    public synchronized List<Guest> getGuestMembers() {
        return new ArrayList<>(guestMembers);
    }

    public synchronized void addGuestMember(Guest guest) {
        guestMembers.add(guest);
    }

    public boolean isFilterFoodLog() {
        return filterFoodLog;
    }

    public void setFilterFoodLog(boolean filterFoodLog) {
        this.filterFoodLog = filterFoodLog;
    }

    public int getFilterDays() {
        return filterDays;
    }

    public void setFilterDays(int filterDays) {
        this.filterDays = filterDays;
    }
}
