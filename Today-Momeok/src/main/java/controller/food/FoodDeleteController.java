package controller.food;

import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.service.FoodManager;

public class FoodDeleteController implements Controller {

    private final FoodManager foodManager = FoodManager.getInstance();

    @Override
    public String execute(HttpServletRequest request,
                         HttpServletResponse response) throws Exception {

        if (!"POST".equals(request.getMethod())) {
            response.setHeader("Allow", "POST");
            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            return null;
        }

        if (!UserSessionUtils.isAdmin(request.getSession(false))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return null;
        }

        // 음식 ID 가져오기
        String foodIdStr = request.getParameter("foodId");

        if (foodIdStr == null || foodIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return null;
        }

        int foodId;

        try {
            foodId = Integer.parseInt(foodIdStr);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return null;
        }

        // 음식 삭제
        int result = foodManager.deleteFood(foodId);

        if (result <= 0) {
            request.setAttribute("errorMessage", "음식 삭제에 실패했습니다.");
            return "/food/foodSearch.jsp";
        }

        // 삭제 성공 후 목록으로 이동
        return "redirect:/food/search";
    }
}
