package controller.food;

import java.io.IOException;

import controller.Controller;
import controller.ImageUploadController;
import controller.ImageUploadController.UploadedImage;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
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

        Part imagePart;
        try {
            imagePart = ImageUploadController.getPart(request, "image");
        } catch (IllegalStateException e) {
            request.setAttribute("errorMessage", "이미지는 5 MB 이하로 선택해주세요.");
            return "/food/updateFood.jsp";
        } catch (ServletException | IOException e) {
            request.setAttribute("errorMessage", "첨부 파일을 읽을 수 없습니다. 다시 선택해주세요.");
            return "/food/updateFood.jsp";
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

        UploadedImage image;
        try {
            image = ImageUploadController.read(imagePart);
        } catch (IOException e) {
            request.setAttribute("food", new Food(foodId, foodName, foodCategory, foodCalories, null, null));
            request.setAttribute("errorMessage",
                    "읽을 수 있는 JPEG, PNG, GIF 또는 BMP 이미지를 선택해주세요. 최대 5 MB, 1,600만 픽셀입니다.");
            return "/food/updateFood.jsp";
        }

        Food existingFood = foodManager.findFoodById(foodId);
        if (existingFood == null) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            request.setAttribute("errorMessage", "수정할 음식을 찾을 수 없습니다.");
            return "/food/updateFood.jsp";
        }

        Food food = new Food(foodId, foodName, foodCategory, foodCalories,
                image == null ? existingFood.getFoodImage() : image.bytes(),
                image == null ? existingFood.getFoodImageExt() : image.extension());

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
