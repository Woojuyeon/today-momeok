package controller.group;

import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Group;
import model.service.GroupManager;

public class ApplyMemberGroupController implements Controller {
    private final GroupManager groupManager = new GroupManager();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        HttpSession session = request.getSession(false);
        String userId = session == null ? null : UserSessionUtils.getLoginUserId(session);
        if (userId == null) {
            return "redirect:/login";
        }

        if ("GET".equals(request.getMethod())) {
            request.setAttribute("favoriteGroupList", groupManager.findFavoriteGroups(userId));
            return "/group/applygrouplist.jsp";
        }
        if (!"POST".equals(request.getMethod())) {
            return "redirect:/group";
        }

        int groupId;
        try {
            groupId = Integer.parseInt(request.getParameter("groupId"));
            if (groupId <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            return "redirect:/group/favoritegrouplist";
        }

        Group favoriteGroup = groupManager.findFavoriteGroup(groupId, userId);
        if (favoriteGroup == null) {
            return "redirect:/group/favoritegrouplist";
        }

        Group group = (Group) session.getAttribute("group");
        if (group == null) {
            group = groupManager.createGroup(userId, null);
            session.setAttribute("group", group);
        }
        group.setMembers(favoriteGroup.getMembers());
        return "redirect:/group";
    }
}
