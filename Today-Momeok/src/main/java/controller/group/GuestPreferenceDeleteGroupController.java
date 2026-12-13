package controller.group;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.domain.Guest;
import model.service.FoodManager;

public class GuestPreferenceDeleteGroupController extends GuestPreferenceGroupController {
    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        Guest draft = prepare(request, response, false);
        if (draft == null) { response.setStatus(HttpServletResponse.SC_GONE); return "/group/guestexpired.jsp"; }
        if (!"POST".equals(request.getMethod())) {
            response.setHeader("Allow", "POST"); response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            return "/group/guestexpired.jsp";
        }
        boolean like = isLike(request);
        try {
            int id = Integer.parseInt(request.getParameter("foodId"));
            if (id <= 0 || !draft.delete(like, id)) throw new IllegalArgumentException();
        } catch (IllegalArgumentException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            pageAttributes(request, like);
            var selected = draft.ids(like);
            request.setAttribute("foods", FoodManager.getInstance().searchFoods(null, null).stream()
                    .filter(food -> selected.contains(food.getFoodId()))
                    .toList());
            request.setAttribute("errorMessage", "삭제할 음식을 찾을 수 없습니다.");
            return "/group/guestpreference.jsp";
        }
        return listRedirect(like, request.getParameter("token"));
    }
}
