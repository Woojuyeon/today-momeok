package controller.preference;

import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Preference;
import model.service.PreferenceManager;

public class PreferenceController implements Controller {
    public enum Action {
        LIST, ADD, DELETE
    }

    private final PreferenceManager preferenceManager = PreferenceManager.getInstance();
    private final boolean liked;
    private final Action action;

    public PreferenceController(boolean liked, Action action) {
        this.liked = liked;
        this.action = action;
    }

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String allowedMethod = action == Action.LIST ? "GET" : "POST";
        if (!allowedMethod.equals(request.getMethod())) {
            response.setHeader("Allow", allowedMethod);
            response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            return errorView();
        }

        HttpSession session = request.getSession(false);
        String userId = session == null ? null : UserSessionUtils.getLoginUserId(session);
        if (userId == null) {
            return "redirect:/login";
        }

        if (action == Action.LIST) {
            request.setAttribute("foods", liked
                    ? preferenceManager.getLikeFood(userId) : preferenceManager.getHateFood(userId));
            return liked ? "/preference/likeFood.jsp" : "/preference/hateFood.jsp";
        }

        int foodId;
        try {
            foodId = Integer.parseInt(request.getParameter("foodId"));
            if (foodId <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return errorView();
        }

        if (action == Action.ADD) {
            boolean added = liked
                    ? preferenceManager.addLikeFood(userId, foodId)
                    : preferenceManager.addHateFood(userId, foodId);
            if (!added) {
                request.setAttribute("preferenceAddFailed", true);
                request.setAttribute("preference", new Preference(userId, foodId));
                return liked ? "/preference/addLikefood.jsp" : "/preference/addHatefood.jsp";
            }
        } else if (liked) {
            preferenceManager.deleteLikeFood(userId, foodId);
        } else {
            preferenceManager.deleteHateFood(userId, foodId);
        }

        return liked ? "redirect:/preference/like" : "redirect:/preference/hate";
    }

    private String errorView() {
        if (action == Action.ADD) {
            return liked ? "/preference/addLikefood.jsp" : "/preference/addHatefood.jsp";
        }
        return liked ? "/preference/likeFood.jsp" : "/preference/hateFood.jsp";
    }
}
