package controller.foodlog;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import controller.Controller;
import controller.user.LoginController;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Group;
import model.domain.User;
import model.service.FoodLogManager;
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

            request.setAttribute("foodLogList", manager.getFoodLog(userId));

            return "/user/foodlog.jsp";
        }

        //식사 이력 추가
        if (request.getMethod().equals("POST")) {

        	Group group = (Group) session.getAttribute("group");

        	if (group == null) {
        	    log.debug("세션에 그룹 정보가 없습니다.");
        	    return "redirect:/user/foodlog";
        	}

        	Integer groupId = group.getGroupId();
            String foodId = request.getParameter("foodId");
            
            log.debug("전달받은 group: {}", group);
            log.debug("전달받은 foodId: {}", foodId);


            Integer food = (foodId == null || foodId.isEmpty())
                    ? null : Integer.parseInt(foodId);

            Date date = new Date();

            int result = manager.createLog(userId, date, groupId, food);

            if (result > 0) {
                log.debug("식사 이력 추가 성공");
                return "redirect:/user/foodlog";
            } else {
                log.debug("식사 이력 추가 실패");
                return "redirect:/user/foodlog";
            }
        }

        return "redirect:/user/foodlog";
    }

}
