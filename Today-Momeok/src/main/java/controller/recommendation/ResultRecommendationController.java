package controller.recommendation;

import java.util.Base64;
import java.util.List;
import java.util.ArrayList;
import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.*;
import model.domain.Food;
import model.domain.Group;
import model.service.RecommendationManager;

public class ResultRecommendationController implements Controller {
    private static final String RECOMMENDATIONS_KEY = "recommendedFoods";
    private static final int MAX_RECOMMENDATIONS = 10;
    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        HttpSession session = request.getSession(false);
        
        if (session == null || !UserSessionUtils.hasLogined(session)) return "redirect:/login";
        
        boolean newRecommendation = "GET".equals(request.getMethod());
        Group group = newRecommendation ? (Group) session.getAttribute("group") : null;
        if (newRecommendation && group == null) return "redirect:/group";
        
        List<Food> foods;
        if (group != null) {
            List<Food> ranked = new RecommendationManager().recommendGroup(group);
            foods = new ArrayList<>(ranked.subList(0, Math.min(MAX_RECOMMENDATIONS, ranked.size())));
            session.setAttribute(RECOMMENDATIONS_KEY, foods);
        } else {
            @SuppressWarnings("unchecked")
            List<Food> saved = (List<Food>) session.getAttribute(RECOMMENDATIONS_KEY);
            if (saved == null) return "redirect:/group";
            foods = saved;
        }
        request.setAttribute("recommendedFoods", foods);
        
        int index = 0;
        try { index = Integer.parseInt(request.getParameter("index")); } catch (NumberFormatException ignored) { }
        if (!foods.isEmpty()) {
            index = Math.max(0, Math.min(index, foods.size() - 1));
            Food food = foods.get(index);
            request.setAttribute("food", food);
            request.setAttribute("nextIndex", index + 1);
            request.setAttribute("hasOtherFood", index + 1 < foods.size());
            String extension = food.getFoodImageExt();
            if (food.getFoodImage() != null && food.getFoodImage().length > 0 && extension != null) {
                String type = switch (extension.toLowerCase(java.util.Locale.ROOT)) {
                    case "jpg", "jpeg" -> "jpeg";
                    case "png", "gif", "bmp" -> extension.toLowerCase(java.util.Locale.ROOT);
                    default -> null;
                };
                if (type != null) {
                    request.setAttribute("foodImage", Base64.getEncoder().encodeToString(food.getFoodImage()));
                    request.setAttribute("foodImageType", type);
                }
            }
        }
        return "/recommendation/recommandation.jsp";
    }
}
