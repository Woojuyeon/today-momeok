package controller.page;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Base64;
import java.util.Locale;

import controller.Controller;
import controller.user.ProfileImageView;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import model.domain.Food;
import model.service.RecommendationManager;

public class MainViewController implements Controller {
	private final RecommendationManager recommendationManager = new RecommendationManager();

	@Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		HttpSession session = request.getSession(false);
        String userId = session == null ? null : UserSessionUtils.getLoginUserId(session);
        if (userId != null) {
            ProfileImageView.prepare(request, List.of(userId));
        }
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
		return "/mainview.jsp";
	}

}
