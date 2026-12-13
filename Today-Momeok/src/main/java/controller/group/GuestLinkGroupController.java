package controller.group;

import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Group;
import model.service.GuestInvitation;

public class GuestLinkGroupController implements Controller {
    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        if (!"GET".equals(request.getMethod())) return "redirect:/group";
        HttpSession session = request.getSession(false);
        if (session == null || !UserSessionUtils.hasLogined(session)) return "redirect:/login";
        Group group = (Group) session.getAttribute("group");
        if (group == null) return "redirect:/group";
        GuestInvitation invitation = GuestInvitation.create(session, UserSessionUtils.getLoginUserId(session), group);
        String base = request.getRequestURL().toString();
        base = base.substring(0, base.length() - request.getServletPath().length());
        request.setAttribute("inviteUrl", base + "/group/guestmember/?token=" + invitation.getToken());
        return "/group/guestmemberlink.jsp";
    }
}
