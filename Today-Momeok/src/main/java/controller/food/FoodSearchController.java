package controller.food;

import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.domain.Food;
import model.service.FoodManager;

import java.util.List;

public class FoodSearchController implements Controller {

    private final FoodManager foodManager = FoodManager.getInstance();

    @Override
    public String execute(HttpServletRequest request,
                         HttpServletResponse response) throws Exception {

        if (!"GET".equals(request.getMethod())) {
            response.setHeader("Allow", "GET");
            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            return null;
        }

        // 검색 조건 가져오기
        String foodName = request.getParameter("foodName");
        String foodCategory = request.getParameter("foodCategory");

        // 음식 검색
        List<Food> foods = foodManager.searchFoods(foodName, foodCategory);

        // 검색 결과 전달
        request.setAttribute("foods", foods);
        request.setAttribute("canDeleteFood", UserSessionUtils.isAdmin(request.getSession(false)));

        // 검색 조건 유지
        request.setAttribute("foodName", foodName);
        request.setAttribute("foodCategory", foodCategory);

        return "/food/foodSearch.jsp";
    }
}
