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
            if (food.getFoodImage() != null && food.getFoodImage().length > 0) {
                request.setAttribute("foodImage", Base64.getEncoder().encodeToString(food.getFoodImage()));
                String extension = food.getFoodImageExt();
                String type = "png";
                if (extension != null) {
                    String normalized = extension.replace(".", "").toLowerCase(java.util.Locale.ROOT);
                    if (normalized.equals("jpg") || normalized.equals("jpeg")) type = "jpeg";
                    else if (normalized.equals("gif") || normalized.equals("webp")) type = normalized;
                }
                request.setAttribute("foodImageType", type);
            }
        }
        return "/recommendation/recommandation.jsp";
    }
}
