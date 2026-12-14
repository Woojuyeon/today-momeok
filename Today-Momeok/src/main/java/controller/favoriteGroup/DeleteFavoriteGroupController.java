package controller.favoriteGroup;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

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
        if (!"POST".equals(request.getMethod())) {
            return "redirect:/favoritegroup";
        }

        String[] values = request.getParameterValues("groupId");
        if (values == null || values.length == 0) {
            return "redirect:/favoritegroup";
        }

        // 이전에 숨긴 그룹과 이번에 누른 삭제 버튼의 ID를 함께 받는다.
        Set<Integer> pendingIds = new LinkedHashSet<>();
        try {
            for (String value : values) {
                pendingIds.add(Integer.parseInt(value));
            }
        } catch (NumberFormatException e) {
            return "redirect:/favoritegroup";
        }

        String userId = UserSessionUtils.getLoginUserId(session);
        if ("save".equals(request.getParameter("action"))) {
            if (groupManager.deleteFavoriteGroups(List.copyOf(pendingIds), userId)) {
                Group editingGroup = (Group) session.getAttribute("editingFavoriteGroup");
                if (editingGroup != null && pendingIds.contains(editingGroup.getGroupId())) {
                    session.removeAttribute("editingFavoriteGroup");
                }
                return "redirect:/favoritegroup";
            }
            request.setAttribute("deleteFavoriteGroupFailed", true);
            request.setAttribute("errorMessage", "삭제하지 못했습니다. 목록을 확인하고 다시 선택해 주세요.");
            pendingIds.clear();
        }

        try {
            List<Group> groups = groupManager.findFavoriteGroups(userId);
            groups.removeIf(group -> pendingIds.contains(group.getGroupId()));
            request.setAttribute("pendingGroupIds", pendingIds);
            request.setAttribute("favoriteGroupList", groups);
        } catch (FavoriteGroupLookupException e) {
            request.setAttribute("lookupError", e.getMessage());
        }
        return "/favoritegroup/favoritegroup.jsp";
    }
}
