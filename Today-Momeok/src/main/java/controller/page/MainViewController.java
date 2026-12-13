package controller.page;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.User;
import model.dto.UserDTO;
import model.service.UserManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import controller.Controller;
import controller.user.LoginController;
import controller.user.ProfileImageView;
import controller.user.UserSessionUtils;

public class MainViewController implements Controller {
	private static final Logger log = LoggerFactory.getLogger(LoginController.class);

	@Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
		HttpSession session = request.getSession(false);
		String userId = session == null ? null : UserSessionUtils.getLoginUserId(session);
		if (userId != null) {
			ProfileImageView.prepare(request, List.of(userId));
		}
		return "/mainview.jsp";
	}

}
