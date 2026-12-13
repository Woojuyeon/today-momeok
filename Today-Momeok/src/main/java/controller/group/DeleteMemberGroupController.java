package controller.group;

import controller.Controller;
import controller.user.ProfileImageView;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Group;
import model.domain.User;
import model.service.GroupManager;

public class DeleteMemberGroupController implements Controller {
    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        if (!request.getMethod().equals("POST")) {
            return "redirect:/group";
        }

        HttpSession session = request.getSession(false);
        if (session == null || !UserSessionUtils.hasLogined(session)) {
            return "redirect:/login";
        }
        Group group = (Group) session.getAttribute("group");
        if (group == null) {
            return "redirect:/group";
        }

        String memberId = request.getParameter("userId");
        String userId = UserSessionUtils.getLoginUserId(session);
        if (memberId == null || memberId.isBlank()
                || !new GroupManager().removeMember(group, memberId, userId)) {
            request.setAttribute("group", group);
            request.setAttribute("errorMessage", "멤버를 삭제할 수 없습니다.");
            ProfileImageView.prepare(request, group.getMembers().stream().map(User::getUserId).toList());
            return "/group/makegroup.jsp";
        }
        return "redirect:/group";
    }
}
