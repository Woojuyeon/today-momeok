package controller.group;

import java.util.Locale;
import controller.Controller;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.domain.Guest;
import model.service.FoodManager;

public class GuestPreferenceListGroupController extends GuestPreferenceGroupController {
    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        Guest draft = prepare(request, response, true);
        if (draft == null) return "/group/guestexpired.jsp";
        if (!"GET".equals(request.getMethod())) {
            response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            response.setHeader("Allow", "GET");
            return "/group/guestexpired.jsp";
        }
        boolean like = isLike(request);
        pageAttributes(request, like);
        String name = request.getParameter("foodName");
        String category = request.getParameter("foodCategory");
        String query = name == null ? "" : name.strip().toLowerCase(Locale.ROOT);
        var selected = draft.ids(like);
        request.setAttribute("foods", FoodManager.getInstance().searchFoods(null, null).stream()
                .filter(food -> selected.contains(food.getFoodId()))
                .filter(food -> query.isEmpty() || food.getFoodName().toLowerCase(Locale.ROOT).contains(query))
                .filter(food -> category == null || category.isEmpty() || category.equals(food.getFoodCategory()))
                .toList());
        return "/group/guestpreference.jsp";
    }
}
