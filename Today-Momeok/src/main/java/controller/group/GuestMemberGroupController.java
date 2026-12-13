package controller.group;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.dao.UserDAO;
import model.domain.Guest;
import model.domain.User;
import model.service.GuestInvitation;

public class GuestMemberGroupController extends GuestPreferenceGroupController {
    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        boolean get = "GET".equals(request.getMethod());
        Guest draft = prepare(request, response, get);
        if (draft == null) { response.setStatus(HttpServletResponse.SC_GONE); return "/group/guestexpired.jsp"; }
        User host = new UserDAO().findById((String) request.getAttribute("hostId"));
        if (host != null) request.setAttribute("hostName", host.getUserName());
        request.setAttribute("likeCount", draft.ids(true).size());
        request.setAttribute("hateCount", draft.ids(false).size());
        if (get) return "/group/guestmember.jsp";
        if (!"POST".equals(request.getMethod())) {
            response.setHeader("Allow", "GET, POST"); response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            return "/group/guestexpired.jsp";
        }
        String name = request.getParameter("name");
        name = name == null ? "" : name.trim();
        if (name.isEmpty() || name.length() > 20) {
            request.setAttribute("errorMessage", "이름을 입력해 주세요.");
            return "/group/guestmember.jsp";
        }
        String token = request.getParameter("token");
        synchronized (request.getSession(false)) {
            GuestInvitation invitation = GuestInvitation.find(token);
            if (request.getSession(false).getAttribute(key(token)) != draft
                    || invitation == null || !invitation.addGuest(draft.withName(name))) {
                response.setStatus(HttpServletResponse.SC_GONE);
                return "/group/guestexpired.jsp";
            }
            request.getSession(false).removeAttribute(key(token));
        }
        return "/group/guestresult.jsp";
    }
}
