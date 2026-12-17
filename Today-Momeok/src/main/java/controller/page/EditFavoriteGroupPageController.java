package controller.page;

import controller.Controller;
import java.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import model.domain.User;
import model.service.UserManager;
import model.domain.Group;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class EditFavoriteGroupPageController implements Controller {

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Map<String, String> sources = new HashMap<>();
        if (request.getSession(false) != null
                && request.getSession(false).getAttribute("editingFavoriteGroup") instanceof Group group) {
            loadProfileImages(group.getMembers(), sources);
        }
        if (request.getAttribute("searchResults") instanceof Iterable<?> results) {
            loadProfileImages(results, sources);
        }
        request.setAttribute("profileImageSources", sources);
        return "/favoritegroup/editfavoritegroup.jsp";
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
