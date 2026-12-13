package controller.group;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.domain.Food;
import model.domain.Guest;
import model.service.FoodManager;

public class GuestPreferenceAddGroupController extends GuestPreferenceGroupController {
    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        Guest draft = prepare(request, response, false);
        if (draft == null) { response.setStatus(HttpServletResponse.SC_GONE); return "/group/guestexpired.jsp"; }
        if (!"POST".equals(request.getMethod())) {
            response.setHeader("Allow", "POST"); response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            return "/group/guestexpired.jsp";
        }
        boolean like = isLike(request);
        Set<Integer> ids = new LinkedHashSet<>();
        try {
            String[] values = request.getParameterValues("foodId");
            if (values != null) for (String value : values) {
                int id = Integer.parseInt(value);
                if (id <= 0 || !ids.add(id)) throw new IllegalArgumentException();
            }
            List<Food> foods = FoodManager.getInstance().searchFoods(null, null).stream()
                    .filter(food -> ids.contains(food.getFoodId())).toList();
            if (ids.isEmpty() || foods.size() != ids.size() || !draft.add(like, foods)) throw new IllegalArgumentException();
            return listRedirect(like, request.getParameter("token"));
        } catch (IllegalArgumentException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            pageAttributes(request, like);
            request.setAttribute("errorMessage", "추가할 음식을 다시 선택해 주세요. 이미 선택한 음식은 추가할 수 없습니다.");
            request.setAttribute("foods", FoodManager.getInstance().searchFoods(
                    request.getParameter("foodName"), request.getParameter("foodCategory")).stream()
                    .filter(food -> !draft.contains(food.getFoodId())).toList());
            return "/group/guestpreferenceadd.jsp";
        }
    }
}
