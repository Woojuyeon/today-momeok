package controller.favoriteGroup;

import controller.Controller;
import controller.page.EditFavoriteGroupPageController;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Group;
import model.service.FavoriteGroupLookupException;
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

        if (!"GET".equals(request.getMethod()) && !"POST".equals(request.getMethod())) {
            return "redirect:/favoritegroup";
        }

        int groupId;
        try {
            groupId = Integer.parseInt(request.getParameter("groupId"));
        } catch (NumberFormatException e) {
            return "redirect:/favoritegroup";
        }

        String userId = UserSessionUtils.getLoginUserId(session);
        if ("GET".equals(request.getMethod())) {
            try {
                Group favoriteGroup = groupManager.findFavoriteGroup(groupId, userId);
                if (favoriteGroup == null) {
                    return "redirect:/favoritegroup";
                }
                session.setAttribute("editingFavoriteGroup", favoriteGroup);
            } catch (FavoriteGroupLookupException e) {
                request.setAttribute("lookupError", e.getMessage());
                return "/favoritegroup/favoritegroup.jsp";
            }
            return pageController.execute(request, response);
        }

        Group editingGroup = (Group) session.getAttribute("editingFavoriteGroup");
        if (editingGroup == null || editingGroup.getGroupId() != groupId) {
            return "redirect:/favoritegroup";
        }

        try {
            if (editingGroup.getMembers().size() < 2) {
                request.setAttribute("errorMessage", "같이 먹을 사람을 한 명 이상 추가해 주세요.");
            } else if (groupManager.editFavoriteGroup(groupId, editingGroup, userId) == null) {
                request.setAttribute("errorMessage", "저장하지 못했습니다. 같은 구성의 즐겨찾기가 있는지 확인하고 다시 시도해 주세요.");
            } else {
                session.removeAttribute("editingFavoriteGroup");
                return "redirect:/favoritegroup";
            }
        } catch (FavoriteGroupLookupException e) {
            request.setAttribute("errorMessage", e.getMessage());
        }

        return pageController.execute(request, response);
    }
}
