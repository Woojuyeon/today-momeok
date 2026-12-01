package controller.recommendation;

import java.util.Base64;
import java.util.List;
import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.*;
import model.domain.Food;
import model.domain.Group;
import model.service.RecommendationManager;

public class ResultRecommendationController implements Controller {
    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
    	// 헐 이거 fowarding 된 controller 라서 request.getMethod()가 필요 없음
    	
        HttpSession session = request.getSession(false);
        
        if (session == null || !UserSessionUtils.hasLogined(session)) return "redirect:/login";
        
        Group group = (Group) request.getAttribute("group");
        
        if (group == null) {
        	group = (Group) session.getAttribute("group");
        	return "redirect:/group";
        }
        	

        List<Food> foods = new RecommendationManager().recommendGroup(group);
        
        int index = 0;
        try { index = Integer.parseInt(request.getParameter("index")); } catch (NumberFormatException ignored) { }
        if (!foods.isEmpty()) {
            index = Math.floorMod(index, foods.size());
            Food food = foods.get(index);
            request.setAttribute("food", food);
            request.setAttribute("nextIndex", (index + 1) % foods.size());
            request.setAttribute("hasOtherFood", foods.size() > 1);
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
