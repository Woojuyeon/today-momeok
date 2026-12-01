package controller.food;

import controller.Controller;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.domain.Food;
import model.service.FoodManager;

public class UpdateFoodController implements Controller {

    private final FoodManager foodManager = FoodManager.getInstance();

    @Override
    public String execute(HttpServletRequest request,
                         HttpServletResponse response) throws Exception {

        if (!"POST".equals(request.getMethod())) {
            response.setHeader("Allow", "POST");
            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            return null;
        }

        // 1. 요청 파라미터
        String foodIdStr = request.getParameter("foodId");
        String foodName = request.getParameter("foodName");
        String foodCategory = request.getParameter("foodCategory");
        String calorieStr = request.getParameter("foodCalorie");

        // 2. 필수 입력 검사
        if (foodIdStr == null || foodName == null || foodName.trim().isEmpty()
                || foodCategory == null || foodCategory.isEmpty()
                || calorieStr == null || calorieStr.isEmpty()) {

            request.setAttribute("errorMessage", "모든 항목을 입력해주세요.");
            return "/food/updateFood.jsp";
        }

        int foodId;
        int foodCalories;

        try {
            foodId = Integer.parseInt(foodIdStr);
            foodCalories = Integer.parseInt(calorieStr);
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "잘못된 입력값입니다.");
            return "/food/updateFood.jsp";
        }

        if (foodCalories < 0) {
            request.setAttribute("errorMessage", "칼로리는 0 이상이어야 합니다.");
            return "/food/updateFood.jsp";
        }

        foodName = foodName.trim();

        // 3. 기존 음식 조회
        Food existingFood = foodManager.findFoodById(foodId);

        if (existingFood == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return null;
        }

        // 4. 수정 데이터 생성
        Food food = new Food(
                foodId,
                foodName,
                foodCategory,
                foodCalories,
                existingFood.getFoodImage(),
                existingFood.getFoodImageExt()
        );

        // 5. 수정 처리
        Food updatedFood = foodManager.updateFood(food);

        if (updatedFood == null) {
            request.setAttribute("errorMessage", "음식 수정에 실패했습니다.");
            request.setAttribute("food", food);
            return "/food/updateFood.jsp";
        }

        // 6. 수정 성공
        return "redirect:/food/search";
    }
}
