
package controller.food;

import java.io.IOException;

import controller.Controller;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.domain.Food;
import model.service.FoodManager;

public class CreateFoodController implements Controller {

    private FoodManager foodManager = FoodManager.getInstance();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String foodName = request.getParameter("foodName");
        String foodCategory = request.getParameter("foodCategory");
        String foodCalorie = request.getParameter("foodCalorie");

        if (foodName == null || foodCategory == null || foodCalorie == null
                || foodName.trim().isEmpty()
                || foodCategory.trim().isEmpty()
                || foodCalorie.trim().isEmpty()) {

            request.setAttribute("error", "모든 항목을 입력해주세요.");
            return "forward:/food/createPage";
        }

        int calories;

        try {
            calories = Integer.parseInt(foodCalorie);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "칼로리는 숫자로 입력해주세요.");
            return "forward:/food/createPage";
        }

        Food food = new Food(0, foodName, foodCategory, calories);

        Food insertedFood = foodManager.insertFood(food);

        if (insertedFood != null) {
            return "redirect:/food/search";
        }

        request.setAttribute("error", "음식 등록에 실패했습니다.");
        return "forward:/food/createPage";
    }
}
