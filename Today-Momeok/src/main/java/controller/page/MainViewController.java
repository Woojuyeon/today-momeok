package controller.page;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.Base64;
import java.util.Locale;

import controller.Controller;
import controller.user.UserSessionUtils;
import model.domain.Food;
import model.domain.User;
import model.service.RecommendationManager;
import model.service.UserManager;

public class MainViewController implements Controller {
	private final RecommendationManager recommendationManager = RecommendationManager.getInstance();

	@Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		HttpSession session = request.getSession(false);
		String userId = session == null ? null : UserSessionUtils.getLoginUserId(session);
		if (userId != null) {
			User user = UserManager.getInstance().getUser(userId);
			if (user != null && user.getImage() != null && user.getImage().length > 0
					&& user.getImageExt() != null) {
				String imageType = switch (user.getImageExt().toLowerCase(Locale.ROOT)) {
					case "jpg", "jpeg" -> "jpeg";
					case "png", "gif", "bmp" -> user.getImageExt().toLowerCase(Locale.ROOT);
					default -> null;
				};
				if (imageType != null) {
					request.setAttribute("ommAvatarImageSource", "data:image/" + imageType
							+ ";base64," + Base64.getEncoder().encodeToString(user.getImage()));
				}
			}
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
