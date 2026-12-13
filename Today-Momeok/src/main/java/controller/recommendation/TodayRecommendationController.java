package controller.recommendation;

import java.util.Base64;
import java.util.Locale;

import controller.Controller;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.domain.Food;
import model.service.RecommendationManager;

public class TodayRecommendationController implements Controller {
    private final RecommendationManager recommendationManager = new RecommendationManager();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Food food = recommendationManager.recommendDaily();
        request.setAttribute("food", food);
        if (food != null && food.getFoodImage() != null && food.getFoodImage().length > 0
                && food.getFoodImageExt() != null) {
            String type = switch (food.getFoodImageExt().toLowerCase(Locale.ROOT)) {
                case "jpg", "jpeg" -> "jpeg";
                case "png", "gif", "bmp" -> food.getFoodImageExt().toLowerCase(Locale.ROOT);
                default -> null;
            };
            if (type != null) {
                request.setAttribute("todayFoodImage", Base64.getEncoder().encodeToString(food.getFoodImage()));
                request.setAttribute("todayFoodImageType", type);
            }
        }
        return "/recommendation/todayfood.jsp";
    }
}
