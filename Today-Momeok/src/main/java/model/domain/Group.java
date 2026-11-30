package model.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Group implements Serializable {
    private static final long serialVersionUID = 1L;
    private int groupId;
    private final List<User> members = new ArrayList<>();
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
    	members.addAll(members);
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
