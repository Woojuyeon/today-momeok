package model.service;

import java.util.Date;
import java.util.List;

import model.dao.FoodLogDAO;
import model.domain.FoodLog;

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
	     return foodLogDAO.getFoodLog(userId);
	     }
	 
	 public int createLog(String userId, Date date, int groupId, int foodId) {
		 return foodLogDAO.createLog(userId, date, groupId, foodId);
		 }
}
