package controller.page;

import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.User;
import model.service.UserManager;

public class UsermenuPageController implements Controller {
    private final String forwardUrl;

    public UsermenuPageController(String forwardUrl) {
        this.forwardUrl = forwardUrl;
    }

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        if (request.getMethod().equals("GET")) {
            HttpSession session = request.getSession(false);
            String userId = session == null ? null : UserSessionUtils.getLoginUserId(session);

            if (userId == null) {
                return "redirect:/login";
            }

            User user = UserManager.getInstance().getUser(userId);
            if (user != null && user.getImage() != null && user.getImage().length > 0) {
                String imageExt = user.getImageExt();
                String imageType = "jpg".equalsIgnoreCase(imageExt) ? "jpeg" : imageExt;
                String imageData = java.util.Base64.getEncoder().encodeToString(user.getImage());
                request.setAttribute("ommAvatarImageSource", "data:image/" + imageType + ";base64," + imageData);
            }

            return forwardUrl;
        }

        return null;
    }
}
