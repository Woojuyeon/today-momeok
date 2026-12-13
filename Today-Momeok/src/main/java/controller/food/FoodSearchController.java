package controller.food;

import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.domain.Food;
import model.service.FoodManager;

import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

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

        // 검색 결과에 이미 포함된 사진을 변환해 추가 조회 없이 목록에 표시한다.
        Map<Integer, String> foodImageSources = new HashMap<>();
        for (Food food : foods) {
            byte[] image = food.getFoodImage();
            String extension = food.getFoodImageExt();
            if (image == null || image.length == 0 || extension == null) {
                continue;
            }
            String mimeType = switch (extension.toLowerCase(Locale.ROOT)) {
                case "jpg", "jpeg" -> "image/jpeg";
                case "png" -> "image/png";
                case "gif" -> "image/gif";
                case "bmp" -> "image/bmp";
                default -> null;
            };
            if (mimeType != null) {
                foodImageSources.put(food.getFoodId(),
                        "data:" + mimeType + ";base64," + Base64.getEncoder().encodeToString(image));
            }
        }

        // 검색 결과 전달
        request.setAttribute("foods", foods);
        request.setAttribute("foodImageSources", foodImageSources);
        request.setAttribute("canDeleteFood", UserSessionUtils.isAdmin(request.getSession(false)));

        // 검색 조건 유지
        request.setAttribute("foodName", foodName);
        request.setAttribute("foodCategory", foodCategory);

        return "/food/foodSearch.jsp";
    }
}
