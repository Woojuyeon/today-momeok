package model.service;

import java.io.Serializable;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSessionBindingEvent;
import jakarta.servlet.http.HttpSessionBindingListener;
import model.domain.Group;

/** 초대는 호스트 세션이 유지되는 동안에만 유효 */
public class GuestInvitation implements HttpSessionBindingListener, Serializable {
    private static final long serialVersionUID = 1L;
    private static final String SESSION_KEY = "guestInvitation";
    private static final Map<String, GuestInvitation> INVITATIONS = new ConcurrentHashMap<>();
    private static final SecureRandom RANDOM = new SecureRandom();
    private final String token;
    private final String hostId;
    private final Group group;
    private volatile boolean active = true;

    private GuestInvitation(String hostId, Group group) {
        byte[] bytes = new byte[32];
        RANDOM.nextBytes(bytes);
        this.token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        this.hostId = hostId;
        this.group = group;
    }

    public static GuestInvitation create(HttpSession session, String hostId, Group group) {
        synchronized (session) {
            GuestInvitation existing = (GuestInvitation) session.getAttribute(SESSION_KEY);
            if (existing != null && existing.group == group && existing.active) return existing;
            GuestInvitation invitation = new GuestInvitation(hostId, group);
            INVITATIONS.put(invitation.token, invitation);
            session.setAttribute(SESSION_KEY, invitation);
            return invitation;
        }
    }

    public static GuestInvitation find(String token) {
        return token == null ? null : INVITATIONS.get(token);
    }

    public synchronized boolean addGuest(model.domain.Guest guest) {
        if (!active) return false;
        group.addGuestMember(guest);
        return true;
    }

    public String getToken() { return token; }
    public String getHostId() { return hostId; }

    @Override
    public synchronized void valueUnbound(HttpSessionBindingEvent event) {
        active = false;
        INVITATIONS.remove(token, this);
    }
}
