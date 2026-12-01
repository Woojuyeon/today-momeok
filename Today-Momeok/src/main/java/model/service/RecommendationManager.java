package model.service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;
import model.dao.FoodDAO;
import model.dao.FoodLogDAO;
import model.dao.PreferenceDAO;
import model.domain.*;

public class RecommendationManager {
    public List<Food> recommendGroup(Group group) {
        List<Integer> likes = new ArrayList<>();
        List<Integer> hates = new ArrayList<>();
        List<Integer> recent = new ArrayList<>();
        
        PreferenceDAO preferences = new PreferenceDAO();
        FoodLogDAO logs = new FoodLogDAO();
        Instant cutoff = Instant.now().minus(Math.max(0, group.getFilterDays()), ChronoUnit.DAYS);
        
        for (User member : group.getMembers()) {
            preferences.findLikes(member.getUserId()).forEach(food -> likes.add(food.getFoodId()));
            preferences.findHates(member.getUserId()).forEach(food -> hates.add(food.getFoodId()));
            if (group.isFilterFoodLog()) {
                for (FoodLog log : logs.getFoodLog(member.getUserId())) {
                    if (log.getFoodId() != null && log.getEatenDate() != null && !log.getEatenDate().toInstant().isBefore(cutoff)) {
                        recent.add(log.getFoodId());
                    }
                }
            }
        }
        return rankFoods(new FoodDAO().searchAllFoods(), likes, hates, recent);
    }

    static List<Food> rankFoods(List<Food> foods, List<Integer> likes, List<Integer> hates, List<Integer> recent) {
        Set<Integer> excluded = new HashSet<>(recent);
        Set<Integer> disliked = new HashSet<>(hates);
        Map<Integer, Integer> scores = new HashMap<>();
        
        // 좋아하는 음식에 가점 10점, 싫어하는 음식에 감섬 19점
        likes.forEach(id -> scores.merge(id, 10, Integer::sum));
        hates.forEach(id -> scores.merge(id, -19, Integer::sum));
        
        List<Food> result = new ArrayList<>();
        
        for (Food food : foods) if (!excluded.contains(food.getFoodId())) result.add(food);
        
        Collections.shuffle(result);
        result.sort(Comparator.comparing((Food food) -> disliked.contains(food.getFoodId()))
                .thenComparing(Comparator.comparingInt((Food food) -> scores.getOrDefault(food.getFoodId(), 0)).reversed()));
        return result;
    }
}
