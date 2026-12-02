package controller.preference;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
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

public class PreferenceController implements Controller {
    public enum Action {
        LIST, SEARCH, ADD, DELETE
    }

    private final PreferenceManager preferences = PreferenceManager.getInstance();
    private final boolean like;
    private final Action action;

    public PreferenceController(boolean like, Action action) {
        this.like = like;
        this.action = action;
    }

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        HttpSession session = request.getSession(false);
        String userId = session == null ? null : UserSessionUtils.getLoginUserId(session);
        if (userId == null) {
            return "redirect:/login";
        }

        String kind = like ? "/like" : "/hate";
        boolean addPage = action == Action.SEARCH || action == Action.ADD;
        String view = addPage
                ? (like ? "/preference/addLikefood.jsp" : "/preference/addHatefood.jsp")
                : (like ? "/preference/likeFood.jsp" : "/preference/hateFood.jsp");

        String method = action == Action.LIST || action == Action.SEARCH ? "GET" : "POST";
        if (!method.equals(request.getMethod())) {
            response.setHeader("Allow", method);
            response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            request.setAttribute("errorMessage", "허용되지 않는 요청 방식입니다.");
            return view;
        }

        if (action == Action.LIST) {
            showList(request, userId);
            return view;
        }

        if (action == Action.SEARCH) {
            if (like || request.getParameter("foodName") != null || request.getParameter("foodCategory") != null) {
                showSearch(request, userId);
            }
            return view;
        }

        String[] selectedIds = request.getParameterValues("foodId");
        Set<Integer> foodIds = new LinkedHashSet<>();
        try {
            if (selectedIds != null) {
                for (String selectedId : selectedIds) {
                    int foodId = Integer.parseInt(selectedId);
                    if (foodId <= 0) {
                        throw new NumberFormatException();
                    }
                    foodIds.add(foodId);
                }
            }
        } catch (NumberFormatException e) {
            foodIds.clear();
        }
        if (foodIds.isEmpty() || (action == Action.DELETE && foodIds.size() != 1)) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.setAttribute("errorMessage", "음식을 선택해 주세요.");
            if (action == Action.ADD) {
                showSearch(request, userId);
            }
            return view;
        }

        String listRedirect = "redirect:/preference" + kind;
        if (action == Action.ADD) {
            List<Integer> selectedFoods = List.copyOf(foodIds);
            int added = like ? preferences.addLikeFoods(userId, selectedFoods)
                    : preferences.addHateFoods(userId, selectedFoods);
            if (added == 0) {
                response.setStatus(HttpServletResponse.SC_CONFLICT);
                request.setAttribute("errorMessage", "목록이 변경되었습니다. 추가할 음식을 다시 선택해 주세요.");
                showSearch(request, userId);
                return view;
            }
            return listRedirect;
        }

        int foodId = foodIds.iterator().next();
        if (like) {
            preferences.deleteLikeFood(userId, foodId);
        } else {
            preferences.deleteHateFood(userId, foodId);
        }

        return listRedirect;
    }

    private void showSearch(HttpServletRequest request, String userId) {
        Set<Integer> registeredFoodIds = Stream.concat(
                preferences.getLikeFood(userId).stream(), preferences.getHateFood(userId).stream())
                .map(Food::getFoodId)
                .collect(Collectors.toSet());
        List<Food> foods = FoodManager.getInstance().searchFoods(
                request.getParameter("foodName"), request.getParameter("foodCategory"));
        request.setAttribute("foods", foods.stream()
                .filter(food -> !registeredFoodIds.contains(food.getFoodId()))
                .toList());
    }

    private void showList(HttpServletRequest request, String userId) {
        String name = request.getParameter("foodName");
        String category = request.getParameter("foodCategory");
        String query = name == null ? "" : name.strip().toLowerCase(Locale.ROOT);
        List<Food> foods = like ? preferences.getLikeFood(userId) : preferences.getHateFood(userId);
        request.setAttribute("foods", foods.stream()
                .filter(food -> query.isEmpty() || food.getFoodName().toLowerCase(Locale.ROOT).contains(query))
                .filter(food -> category == null || category.isEmpty() || category.equals(food.getFoodCategory()))
                .toList());
    }
}
