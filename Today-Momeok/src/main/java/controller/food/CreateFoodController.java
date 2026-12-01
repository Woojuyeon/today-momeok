
package controller.food;

import java.io.IOException;

import controller.Controller;
import controller.ImageUploadController;
import controller.ImageUploadController.UploadedImage;
import controller.user.UserSessionUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import model.domain.Food;
import model.service.FoodManager;

public class CreateFoodController implements Controller {

    private static final String FORM_VIEW = "/food/newFood.jsp";
    private final FoodManager foodManager = FoodManager.getInstance();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || UserSessionUtils.getLoginUserId(session) == null) {
            return "redirect:/login";
        }
        if (!"POST".equals(request.getMethod())) {
            return "redirect:/food/createPage";
        }

        Part imagePart;
        try {
            imagePart = ImageUploadController.getPart(request, "image");
        } catch (IllegalStateException e) {
            request.setAttribute("errorMessage", "이미지는 5 MB 이하로 선택해주세요.");
            return FORM_VIEW;
        } catch (ServletException | IOException e) {
            request.setAttribute("errorMessage", "첨부 파일을 읽을 수 없습니다. 다시 선택해주세요.");
            return FORM_VIEW;
        }

        String foodName = request.getParameter("foodName");
        String foodCategory = request.getParameter("foodCategory");
        String foodCalorie = request.getParameter("foodCalorie");
        request.setAttribute("foodName", foodName);
        request.setAttribute("foodCategory", foodCategory);
        request.setAttribute("foodCalorie", foodCalorie);

        if (foodName == null || foodCategory == null || foodCalorie == null
                || foodName.trim().isEmpty()
                || foodCategory.trim().isEmpty()
                || foodCalorie.trim().isEmpty()) {

            request.setAttribute("errorMessage", "음식 이름, 카테고리, 칼로리를 입력해주세요.");
            return FORM_VIEW;
        }

        int calories;

        try {
            calories = Integer.parseInt(foodCalorie);
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "칼로리는 숫자로 입력해주세요.");
            return FORM_VIEW;
        }

        if (calories < 0) {
            request.setAttribute("errorMessage", "칼로리는 0 이상이어야 합니다.");
            return FORM_VIEW;
        }

        UploadedImage image;
        try {
            image = ImageUploadController.read(imagePart);
        } catch (IOException e) {
            request.setAttribute("errorMessage",
                    "읽을 수 있는 JPEG, PNG, GIF 또는 BMP 이미지를 선택해주세요. 최대 5 MB, 1,600만 픽셀입니다.");
            return FORM_VIEW;
        }

        Food food = new Food(0, foodName.trim(), foodCategory, calories,
                image == null ? null : image.bytes(),
                image == null ? null : image.extension());

        Food insertedFood = foodManager.insertFood(food);

        if (insertedFood != null) {
            return "redirect:/food/search";
        }

        request.setAttribute("errorMessage", "음식 등록에 실패했습니다.");
        return FORM_VIEW;
    }
}
