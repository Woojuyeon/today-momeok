package model.service;

import java.time.Instant;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Supplier;
import model.dao.FoodDAO;
import model.dao.FoodLogDAO;
import model.dao.PreferenceDAO;
import model.domain.*;

public class RecommendationManager {
    private static final ZoneId RECOMMENDATION_ZONE = ZoneId.of("Asia/Seoul");
    private static final RecommendationManager INSTANCE = new RecommendationManager();
    private LocalDate dailyDate;
    private Food dailyFood;
    private final Clock dailyClock;
    private final Supplier<List<Food>> dailyFoods;

    public RecommendationManager() {
        this(Clock.system(RECOMMENDATION_ZONE), () -> new FoodDAO().searchAllFoods());
    }

    public static RecommendationManager getInstance() {
        return INSTANCE;
    }

    RecommendationManager(Clock dailyClock, Supplier<List<Food>> dailyFoods) {
        this.dailyClock = dailyClock;
        this.dailyFoods = dailyFoods;
    }

    public synchronized Food recommendDaily() {
        LocalDate today = LocalDate.now(dailyClock.withZone(RECOMMENDATION_ZONE));
        if (!today.equals(dailyDate) || dailyFood == null) {
            List<Food> foods = dailyFoods.get();
            if (foods.isEmpty()) {
                dailyFood = null;
                dailyDate = null;
                return null;
            }
            dailyFood = foods.get(java.util.concurrent.ThreadLocalRandom.current().nextInt(foods.size()));
            dailyDate = today;
        }
        return dailyFood;
    }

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
        for (Guest guest : group.getGuestMembers()) {
            likes.addAll(guest.getLikes());
            hates.addAll(guest.getHates());
        }
        return rankFoods(new FoodDAO().searchAllFoods(), likes, hates, recent, recommendDaily());
    }

    static List<Food> rankFoods(List<Food> foods, List<Integer> likes, List<Integer> hates, List<Integer> recent, Food dailyFood) {
        Set<Integer> excluded = new HashSet<>(recent);
        Map<Integer, Integer> scores = new HashMap<>();
        
        // 좋아하는 음식에 가점 10점, 싫어하는 음식에 감섬 19점, 오늘의 음식에 가점 5점
        likes.forEach(id -> scores.merge(id, 10, Integer::sum));
        hates.forEach(id -> scores.merge(id, -19, Integer::sum));
        if (dailyFood != null) scores.merge(dailyFood.getFoodId(), 5, Integer::sum);
        
        List<Food> result = new ArrayList<>();
        
        for (Food food : foods) if (!excluded.contains(food.getFoodId())) result.add(food);
        
        Collections.shuffle(result);
        result.sort(Comparator.comparingInt((Food food) -> scores.getOrDefault(food.getFoodId(), 0)).reversed());
        return result;
    }
}
