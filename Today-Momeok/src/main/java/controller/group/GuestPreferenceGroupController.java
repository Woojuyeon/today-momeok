package controller.group;

import controller.Controller;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Guest;
import model.service.GuestInvitation;

/** 게스트 세션의 초대별 선택 상태와 공통 화면 정보를 준비한다. */
public abstract class GuestPreferenceGroupController implements Controller {
    protected Guest prepare(HttpServletRequest request, HttpServletResponse response, boolean create) {
        String token = request.getParameter("token");
        GuestInvitation invitation = GuestInvitation.find(token);
        if (invitation == null) {
            response.setStatus(HttpServletResponse.SC_GONE);
            return null;
        }
        request.setAttribute("token", token);
        request.setAttribute("hostId", invitation.getHostId());
        HttpSession session = request.getSession(create);
        if (session == null) return null;
        synchronized (session) {
            String key = key(token);
            Guest draft = (Guest) session.getAttribute(key);
            if (draft == null && create) {
                draft = new Guest();
                session.setAttribute(key, draft);
            }
            return draft;
        }
    }

    protected static String key(String token) { return "guestPreference:" + token; }
    protected boolean isLike(HttpServletRequest request) { return request.getServletPath().contains("/like"); }
    protected String kind(boolean like) { return like ? "like" : "hate"; }
    protected String listRedirect(boolean like, String token) {
        return "redirect:/group/guestmember/" + kind(like) + "?token=" + token;
    }
    protected void pageAttributes(HttpServletRequest request, boolean like) {
        request.setAttribute("kind", kind(like));
        request.setAttribute("title", like ? "좋아하는 음식" : "싫어하는 음식");
    }
}
