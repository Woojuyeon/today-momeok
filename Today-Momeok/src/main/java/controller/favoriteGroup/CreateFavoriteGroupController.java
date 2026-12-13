package controller.favoriteGroup;

import controller.Controller;
import controller.page.CreateFavoriteGroupPageController;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Group;
import model.domain.User;
import model.service.FavoriteGroupCreationException;
import model.service.GroupManager;

public class CreateFavoriteGroupController implements Controller {
    private final CreateFavoriteGroupPageController pageController = new CreateFavoriteGroupPageController();
    private final GroupManager groupManager = new GroupManager();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        HttpSession session = request.getSession(false);
        if (session == null || !UserSessionUtils.hasLogined(session)) {
            return "redirect:/login";
        }

        String userId = UserSessionUtils.getLoginUserId(session);
        if ("GET".equals(request.getMethod())) {
            User user = groupManager.findMemberById(userId);
            if (user == null) {
                return "redirect:/login";
            }

            Group favoriteGroup = groupManager.createGroup(userId, user.getUserName());
            session.setAttribute("favoriteGroup", favoriteGroup);
            return pageController.execute(request, response);
        }

        if (!"POST".equals(request.getMethod())) {
            return "redirect:/favoritegroup";
        }

        Group favoriteGroup = (Group) session.getAttribute("favoriteGroup");
        if (favoriteGroup == null) {
            return "redirect:/favoritegroup/create";
        }

        try {
            groupManager.createFavoriteGroup(favoriteGroup, userId);
            session.removeAttribute("favoriteGroup");
            return "redirect:/favoritegroup";
        } catch (FavoriteGroupCreationException e) {
            request.setAttribute("favoriteAddFailed", true);
            request.setAttribute("e", e);
            request.setAttribute("errorMessage", e.getMessage());
            return pageController.execute(request, response);
        }
    }
}
