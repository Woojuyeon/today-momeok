package controller.favoriteGroup;

import controller.Controller;
import controller.page.EditFavoriteGroupPageController;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Group;
import model.service.GroupManager;

public class EditFavoriteGroupController implements Controller {
    private final EditFavoriteGroupPageController pageController = new EditFavoriteGroupPageController();
    private final GroupManager groupManager = new GroupManager();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        HttpSession session = request.getSession(false);
        if (session == null || !UserSessionUtils.hasLogined(session)) {
            return "redirect:/login";
        }

        if (!"GET".equals(request.getMethod())) {
            return "redirect:/favoritegroup";
        }

        int groupId;
        try {
            groupId = Integer.parseInt(request.getParameter("groupId"));
        } catch (NumberFormatException e) {
            return "redirect:/favoritegroup";
        }

        String userId = UserSessionUtils.getLoginUserId(session);
        Group favoriteGroup = groupManager.findFavoriteGroup(groupId, userId);
        if (favoriteGroup == null) {
            return "redirect:/favoritegroup";
        }

        session.setAttribute("editingFavoriteGroup", favoriteGroup);
        return pageController.execute(request, response);
    }
}
