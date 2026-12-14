package controller.page;

import java.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.service.GroupManager;
import model.domain.Group;
import model.domain.User;
import model.service.UserManager;

public class MakeGroupPageController implements Controller {
    private final GroupManager groupManager = new GroupManager();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        if (request.getMethod().equals("GET")) {
            HttpSession session = request.getSession(false);
            String userId = session == null ? null : UserSessionUtils.getLoginUserId(session);
            if (userId == null) {
                return "redirect:/login";
            }
            Group group = (Group) session.getAttribute("group");
            if (group == null) {
                group = groupManager.createGroup(userId, null);
                session.setAttribute("group", group);
            }
            prepareGroupView(request, group);
            return "/group/makegroup.jsp";
        }

        return null;
    }

    public static void prepareGroupView(HttpServletRequest request, Group group) throws Exception {
        Map<String, String> profileImageSources = new HashMap<>();
        UserManager userManager = UserManager.getInstance();
        for (User member : group.getMembers()) {
            User user = userManager.getUser(member.getUserId());
            if (user == null || user.getImage() == null || user.getImage().length == 0
                    || user.getImageExt() == null) {
                continue;
            }
            String mimeType = switch (user.getImageExt().toLowerCase(Locale.ROOT)) {
                case "jpg", "jpeg" -> "image/jpeg";
                case "png" -> "image/png";
                case "gif" -> "image/gif";
                case "bmp" -> "image/bmp";
                default -> null;
            };
            if (mimeType != null) {
                profileImageSources.put(member.getUserId(), "data:" + mimeType + ";base64,"
                        + Base64.getEncoder().encodeToString(user.getImage()));
            }
        }
        request.setAttribute("profileImageSources", profileImageSources);
        request.setAttribute("group", group);
    }
}
