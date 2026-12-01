
package controller.food;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Locale;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.stream.MemoryCacheImageInputStream;

import controller.Controller;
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
    private static final long MAX_IMAGE_PIXELS = 16_000_000;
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

        Part image = null;
        String contentType = request.getContentType();
        if (contentType != null && contentType.toLowerCase(Locale.ROOT).startsWith("multipart/form-data")) {
            try {
                image = request.getPart("image");
            } catch (IllegalStateException e) {
                request.setAttribute("errorMessage", "이미지는 5 MB 이하로 선택해주세요.");
                return FORM_VIEW;
            } catch (ServletException | IOException e) {
                request.setAttribute("errorMessage", "첨부 파일을 읽을 수 없습니다. 다시 선택해주세요.");
                return FORM_VIEW;
            }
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

        byte[] imageBytes = null;
        String imageExtension = null;
        if (image != null && (image.getSize() > 0
                || (image.getSubmittedFileName() != null && !image.getSubmittedFileName().isEmpty()))) {
            try (InputStream input = image.getInputStream()) {
                imageBytes = input.readAllBytes();
                imageExtension = readImageExtension(imageBytes, image.getSubmittedFileName());
            } catch (IOException e) {
                request.setAttribute("errorMessage",
                        "읽을 수 있는 JPEG, PNG, GIF 또는 BMP 이미지를 선택해주세요. 최대 1,600만 픽셀입니다.");
                return FORM_VIEW;
            }
        }

        Food food = new Food(0, foodName.trim(), foodCategory, calories, imageBytes, imageExtension);

        Food insertedFood = foodManager.insertFood(food);

        if (insertedFood != null) {
            return "redirect:/food/search";
        }

        request.setAttribute("errorMessage", "음식 등록에 실패했습니다.");
        return FORM_VIEW;
    }

    private String readImageExtension(byte[] imageBytes, String submittedFileName) throws IOException {
        try (ImageInputStream input = new MemoryCacheImageInputStream(
                new ByteArrayInputStream(imageBytes))) {
            Iterator<ImageReader> readers = ImageIO.getImageReaders(input);
            if (!readers.hasNext()) {
                throw new IOException("Unsupported image format");
            }

            ImageReader reader = readers.next();
            try {
                String format = reader.getFormatName().toLowerCase(Locale.ROOT);
                String extension = switch (format) {
                    case "jpeg" -> submittedFileName != null
                            && submittedFileName.toLowerCase(Locale.ROOT).endsWith(".jpeg") ? "jpeg" : "jpg";
                    case "png", "gif", "bmp" -> format;
                    default -> throw new IOException("Unsupported image format");
                };
                reader.setInput(input, true, true);
                if ((long) reader.getWidth(0) * reader.getHeight(0) > MAX_IMAGE_PIXELS) {
                    throw new IOException("Image dimensions exceed the limit");
                }
                reader.read(0);
                return extension;
            } finally {
                reader.dispose();
            }
        }
    }
}
