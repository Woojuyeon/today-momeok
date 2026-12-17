package controller.favoriteGroup;

import java.util.List;

import controller.Controller;
import java.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import model.domain.User;
import model.service.UserManager;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Group;
import model.service.FavoriteGroupLookupException;
import model.service.GroupManager;

public class FavoriteGroupListController implements Controller {
    private final GroupManager groupManager = new GroupManager();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {

        if (request.getMethod().equals("GET")) {
            HttpSession session = request.getSession(false);
            String userId = session == null ? null : UserSessionUtils.getLoginUserId(session);

            if (userId == null) {
                return "redirect:/login";
            }

            try {
                List<Group> favoriteGroupList = groupManager.findFavoriteGroups(userId);
                Map<String, String> sources = new HashMap<>();
                for (Group group : favoriteGroupList) {
                    loadProfileImages(group.getMembers(), sources);
                }
                request.setAttribute("profileImageSources", sources);
                request.setAttribute("favoriteGroupList", favoriteGroupList);
            } catch (FavoriteGroupLookupException e) {
                request.setAttribute("lookupError", e.getMessage());
            }

            if (Boolean.TRUE.equals(request.getAttribute("showFavoriteGroupPage"))) {
                return "/favoritegroup/favoritegroup.jsp";
            }
            return "/favoritegroup/favoritegrouplist.jsp";
        }

        return "redirect:/favoritegroup";
    }

    private void loadProfileImages(Iterable<?> users, Map<String, String> sources) throws Exception {
        UserManager userManager = UserManager.getInstance();
        for (Object item : users) {
            if (!(item instanceof User member) || sources.containsKey(member.getUserId())) {
                continue;
            }
            User user = userManager.getUser(member.getUserId());
            String source = "";
            if (user != null && user.getImage() != null && user.getImage().length > 0
                    && user.getImageExt() != null) {
                String mimeType = switch (user.getImageExt().toLowerCase(Locale.ROOT)) {
                    case "jpg", "jpeg" -> "image/jpeg";
                    case "png" -> "image/png";
                    case "gif" -> "image/gif";
                    case "bmp" -> "image/bmp";
                    default -> null;
                };
                if (mimeType != null) {
                    source = "data:" + mimeType + ";base64,"
                            + Base64.getEncoder().encodeToString(user.getImage());
                }
            }
            sources.put(member.getUserId(), source);
        }
    }
}
