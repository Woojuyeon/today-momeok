package controller.favoriteGroup;

import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Group;
import model.service.FavoriteGroupLookupException;
import model.service.GroupManager;

public class DeleteFavoriteGroupController implements Controller {
    private final GroupManager groupManager = new GroupManager();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        HttpSession session = request.getSession(false);
        if (session == null || !UserSessionUtils.hasLogined(session)) {
            return "redirect:/login";
        }
        if (!"POST".equals(request.getMethod()) || !"confirm".equals(request.getParameter("action"))) {
            return "redirect:/favoritegroup";
        }

        String[] values = request.getParameterValues("groupId");
        if (values == null || values.length != 1) {
            return "redirect:/favoritegroup";
        }

        int groupId;
        try {
            groupId = Integer.parseInt(values[0]);
        } catch (NumberFormatException e) {
            return "redirect:/favoritegroup";
        }

        String userId = UserSessionUtils.getLoginUserId(session);
        if (groupManager.deleteFavoriteGroup(groupId, userId)) {
            Group editingGroup = (Group) session.getAttribute("editingFavoriteGroup");
            if (editingGroup != null && editingGroup.getGroupId() == groupId) {
                session.removeAttribute("editingFavoriteGroup");
            }
            return "redirect:/favoritegroup";
        }

        request.setAttribute("deleteFavoriteGroupFailed", true);
        request.setAttribute("errorMessage", "즐겨찾기를 삭제하지 못했습니다. 목록을 확인하고 다시 시도해 주세요.");
        try {
            request.setAttribute("favoriteGroupList", groupManager.findFavoriteGroups(userId));
        } catch (FavoriteGroupLookupException e) {
            request.setAttribute("lookupError", e.getMessage());
        }
        return "/favoritegroup/favoritegroup.jsp";
    }
}
