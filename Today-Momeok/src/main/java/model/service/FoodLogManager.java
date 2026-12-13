package model.service;

import java.util.Date;
import java.util.List;

import model.dao.FoodLogDAO;
import model.dao.GroupDAO;
import model.domain.FoodLog;
import model.domain.Group;
import model.domain.User;

public class FoodLogManager {
	private static FoodLogManager foodLogManager = new FoodLogManager();
	private FoodLogDAO foodLogDAO;
	
	 private FoodLogManager() {
		 foodLogDAO = new FoodLogDAO();
		 }

	 public static FoodLogManager getInstance() {
		 return foodLogManager;
		 }
	 
	 public List<FoodLog> getFoodLog(String userId) {
	     List<FoodLog> logs = foodLogDAO.getFoodLog(userId);
	     GroupDAO groupDAO = new GroupDAO();
	     for (FoodLog log : logs) {
	         if (log.getGroupId() != null) {
	             log.setMembers(groupDAO.getAllMembers(log.getGroupId()).stream()
	                     .filter(member -> !userId.equals(member.getUserId()))
	                     .map(User::getUserName).toList());
	         }
	     }
	     return logs;
	     }
	 
	 public int createLog(String userId, Date date, Group group, int foodId) {
		 return foodLogDAO.createLog(userId, date, group, foodId);
		 }
}
