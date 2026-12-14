package controller.preference;

import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Food;
import model.service.FoodManager;
import model.service.PreferenceManager;

public class QuickPreferenceController implements Controller {
    public enum Action {
        LIST, LIKE, HATE
    }

    private final PreferenceManager preferences = PreferenceManager.getInstance();
    private final Action action;

    public QuickPreferenceController(Action action) {
        this.action = action;
    }

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        HttpSession session = request.getSession(false);
        String userId = session == null ? null : UserSessionUtils.getLoginUserId(session);
        if (userId == null) {
            return "redirect:/login";
        }
        String view = "/preference/quickPreference.jsp";
        String method = action == Action.LIST ? "GET" : "POST";
        if (!method.equals(request.getMethod())) {
            response.setHeader("Allow", method);
            response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            request.setAttribute("errorMessage", "허용되지 않는 요청 방식입니다.");
            return view;
        }

        Food food = null;
        try {
            if (action == Action.LIST) {
                Set<Integer> registered = Stream.concat(preferences.getLikeFood(userId).stream(),
                        preferences.getHateFood(userId).stream())
                        .map(Food::getFoodId).collect(Collectors.toSet());
                List<Food> foods = FoodManager.getInstance().searchFoods(null, null).stream()
                        .filter(candidate -> !registered.contains(candidate.getFoodId())).toList();
                if (!foods.isEmpty()) {
                    food = foods.get(ThreadLocalRandom.current().nextInt(foods.size()));
                }
            } else {
                String[] ids = request.getParameterValues("foodId");
                if (ids == null || ids.length != 1) {
                    throw new NumberFormatException();
                }
                int foodId = Integer.parseInt(ids[0]);
                if (foodId <= 0) {
                    throw new NumberFormatException();
                }
                request.setAttribute("foodId", foodId);
                food = FoodManager.getInstance().findFoodById(foodId);
                if (food == null) {
                    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    request.setAttribute("errorMessage", "더 이상 선택할 수 없는 음식입니다. 다른 음식을 확인해 주세요.");
                } else if (Stream.concat(preferences.getLikeFood(userId).stream(),
                        preferences.getHateFood(userId).stream()).anyMatch(saved -> saved.getFoodId() == foodId)) {
                    response.setStatus(HttpServletResponse.SC_CONFLICT);
                    request.setAttribute("errorMessage", "이미 등록된 음식입니다. 다른 음식을 확인해 주세요.");
                    food = null;
                } else {
                    boolean added = action == Action.LIKE ? preferences.addLikeFood(userId, foodId)
                            : preferences.addHateFood(userId, foodId);
                    if (added) {
                        return "redirect:/preference/quick";
                    }
                    response.setStatus(HttpServletResponse.SC_CONFLICT);
                    request.setAttribute("errorMessage", "이미 등록된 음식입니다. 다른 음식을 확인해 주세요.");
                }
            }
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.setAttribute("errorMessage", "음식을 다시 선택해 주세요.");
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            request.setAttribute("e", e);
            if (action == Action.LIKE || action == Action.HATE) {
                request.setAttribute("preferenceAddFailed", true);
                request.setAttribute("errorMessage", "저장하지 못했어요. 잠시 후 다시 시도해 주세요.");
            } else {
                request.setAttribute("errorMessage", "음식을 불러오지 못했어요. 잠시 후 다시 시도해 주세요.");
            }
        }
        request.setAttribute("food", food);
        if (food != null && food.getFoodImage() != null && food.getFoodImage().length > 0
                && food.getFoodImageExt() != null) {
            String type = switch (food.getFoodImageExt().toLowerCase(Locale.ROOT)) {
                case "jpg", "jpeg" -> "jpeg";
                case "png", "gif", "bmp" -> food.getFoodImageExt().toLowerCase(Locale.ROOT);
                default -> null;
            };
            if (type != null) {
                request.setAttribute("foodImageSource", "data:image/" + type + ";base64,"
                        + Base64.getEncoder().encodeToString(food.getFoodImage()));
            }
        }
        return view;
    }
}
