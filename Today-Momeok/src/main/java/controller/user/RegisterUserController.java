package controller.user;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import controller.Controller;
import controller.ImageUploadController;
import controller.ImageUploadController.UploadedImage;
import model.domain.User;
import model.service.ExistingUserException;
import model.service.UserManager;
import model.util.PasswordUtil;

public class RegisterUserController implements Controller {
    private static final Logger log = LoggerFactory.getLogger(RegisterUserController.class);

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
       	if (request.getMethod().equals("GET")) {	// GET request: 회원정보 등록 form 요청	
		
			return "/user/registerForm.jsp";   // 검색된 커뮤니티 리스트를 registerForm으로 전송    	
	    }	
       	
       	Part imagePart;
        try {
            imagePart = ImageUploadController.getPart(request, "image");
        } catch (IllegalStateException e) {
            request.setAttribute("errorMessage", "이미지는 5 MB 이하로 선택해주세요.");
            return "/user/registerForm.jsp";
        } catch (ServletException | IOException e) {
            request.setAttribute("errorMessage", "첨부 파일을 읽을 수 없습니다. 다시 선택해주세요.");
            return "/user/registerForm.jsp";
        }
       	
        UploadedImage image;
        try {
            image = ImageUploadController.read(imagePart);
        } catch (IOException e) {
            request.setAttribute("errorMessage",
                    "읽을 수 있는 JPEG, PNG, GIF 또는 BMP 이미지를 선택해주세요. 최대 5 MB, 1,600만 픽셀입니다.");
            return "/user/registerForm.jsp";
        }
        
       	User user = new User();
       	
       	String userId = request.getParameter("userId");
       	String password = request.getParameter("password");
       	String name = request.getParameter("name");
       	String age = request.getParameter("age");
       	String gender = request.getParameter("gender");
		
       	user.setUserId(userId);
       	user.setPassword(PasswordUtil.hashPassword(password));
       	user.setUserName(name);
       	user.setAge(Integer.parseInt(age));
       	user.setGender(gender);
       	
       	if (image != null) {
       	    user.setImage(image.bytes());
       	    user.setImageExt(image.extension());
       	}
       	
        log.debug("Create User : {}", user);

		try {
			UserManager manager = UserManager.getInstance();
			manager.createUser(user);
			
			//세션에 사용자 이이디 저장
			HttpSession session = request.getSession();
			session.setAttribute(UserSessionUtils.USER_SESSION_KEY, userId);
			
			return "redirect:/main";		// 회원가입 성공하면 메인페이지로 redirect
	        
		} catch (ExistingUserException e) {		// 예외 발생 시 회원가입 form으로 forwarding
           request.setAttribute("registerFailed", true);
			request.setAttribute("exception", e);
			request.setAttribute("user", user);
			return "/user/registerForm.jsp";
		}
    }
}
