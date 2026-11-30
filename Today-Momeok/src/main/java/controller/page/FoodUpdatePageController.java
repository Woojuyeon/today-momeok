package controller.page;

import controller.Controller;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.domain.Food;
import model.service.FoodManager;

public class FoodUpdatePageController implements Controller {

    private final FoodManager foodManager = FoodManager.getInstance();

    @Override
    public String execute(HttpServletRequest request,
                         HttpServletResponse response) throws Exception {

        if (!"GET".equals(request.getMethod())) {
            response.setHeader("Allow", "GET");
            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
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

        // 음식 정보 조회
        Food food = foodManager.findFoodById(foodId);

        if (food == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return null;
        }

        // 수정할 음식 정보 전달
        request.setAttribute("food", food);

        return "/food/updateFood.jsp";
    }
}