package controller.group;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.domain.Guest;
import model.service.FoodManager;

public class GuestPreferenceSearchGroupController extends GuestPreferenceGroupController {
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
        request.setAttribute("foods", FoodManager.getInstance().searchFoods(
                request.getParameter("foodName"), request.getParameter("foodCategory")).stream()
                .filter(food -> !draft.contains(food.getFoodId())).toList());
        return "/group/guestpreferenceadd.jsp";
    }
}
