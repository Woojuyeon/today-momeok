package controller.page;

import java.util.List;

import controller.Controller;
import controller.user.ProfileImageView;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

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

            ProfileImageView.prepare(request, List.of(userId));
            return forwardUrl;
        }

        return null;
    }
}
