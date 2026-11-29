package controller.foodlog;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import controller.Controller;
import controller.user.LoginController;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.User;
import model.service.UserManager;

public class FoodlogController implements Controller {
	
	private static final Logger log = LoggerFactory.getLogger(LoginController.class);

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
    	HttpSession session = request.getSession(false);

        //로그인 여부 확인
        if (session == null || session.getAttribute("userId") == null) {
            return "redirect:/login";
        }

        String userId = (String) session.getAttribute("userId");

        FoodLogManager manager = FoodLogManager.getInstance();

        //식사 이력 조회
        if (request.getMethod().equals("GET")) {

            request.setAttribute("foodLogList",
                    manager.getFoodLog(userId));

            return "/food/foodlog.jsp";
        }

        //식사 이력 추가
        if (request.getMethod().equals("POST")) {

            String group = request.getParameter("group");
            String foodId = request.getParameter("foodId");

            return "redirect:/user/menu";
        }

        return "redirect:/user/menu";
    }

}
