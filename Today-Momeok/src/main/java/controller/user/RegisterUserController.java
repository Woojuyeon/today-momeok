package controller.user;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import controller.Controller;
import model.dto.UserDTO;
import model.service.ExistingUserException;
import model.service.UserManager;

public class RegisterUserController implements Controller {
    private static final Logger log = LoggerFactory.getLogger(RegisterUserController.class);

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
       	if (request.getMethod().equals("GET")) {	// GET request: 회원정보 등록 form 요청	
		
			return "/user/registerForm.jsp";   // 검색된 커뮤니티 리스트를 registerForm으로 전송    	
	    }	
       	
       	UserDTO user = new UserDTO();
       	
       	String userId = request.getParameter("userId");
       	String password = request.getParameter("password");
       	String name = request.getParameter("name");
       	String age = request.getParameter("age");
       	String gender = request.getParameter("gender");
		
       	user.setUserId(userId);
       	user.setPassword(password);
       	user.setUserName(name);
       	user.setAge(Integer.parseInt(age));
       	user.setGender(gender);
       	
        log.debug("Create User : {}", user);

		try {
			UserManager manager = UserManager.getInstance();
			manager.createUser(user);
			
			//세션에 사용자 이이디 저장
			HttpSession session = request.getSession();
			session.setAttribute(UserSessionUtils.USER_SESSION_KEY, userId);
			
	        return "redirect:/user/list";		// 사용자 리스트 요청으로 redirect
	        
		} catch (ExistingUserException e) {		// 예외 발생 시 회원가입 form으로 forwarding
           request.setAttribute("registerFailed", true);
			request.setAttribute("exception", e);
			request.setAttribute("user", user);
			return "/user/registerForm.jsp";
		}
    }
}
