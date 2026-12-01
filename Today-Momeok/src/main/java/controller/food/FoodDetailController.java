package controller.food;

import java.util.Base64;
import java.util.Locale;

import controller.Controller;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.domain.Food;
import model.service.FoodManager;

public class FoodDetailController implements Controller {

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

        // 음식 상세 조회
        Food food = foodManager.findFoodById(foodId);

        if (food == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return null;
        }

        // JSP에 전달
        request.setAttribute("food", food);
        String closePath = switch (request.getParameter("from")) {
            case "like" -> "/like";
            case "hate" -> "/hate";
            case null, default -> "/food/search";
        };
        request.setAttribute("closePath", closePath);
        byte[] image = food.getFoodImage();
        String extension = food.getFoodImageExt();
        if (image != null && image.length > 0 && extension != null) {
            String mimeType = switch (extension.toLowerCase(Locale.ROOT)) {
                case "jpg", "jpeg" -> "image/jpeg";
                case "png" -> "image/png";
                case "gif" -> "image/gif";
                case "bmp" -> "image/bmp";
                default -> null;
            };
            if (mimeType != null) {
                request.setAttribute("foodImageSrc", "data:" + mimeType + ";base64,"
                        + Base64.getEncoder().encodeToString(image));
            }
        }

        return "/food/foodDetail.jsp";
    }
}
