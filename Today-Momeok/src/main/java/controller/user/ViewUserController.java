package controller.user;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.Base64;
import java.util.Locale;

import controller.Controller;
import model.domain.User;
import model.service.UserManager;
import model.service.UserNotFoundException;

public class ViewUserController implements Controller {
    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {			
    	// 로그인 여부 확인
    	if (!UserSessionUtils.hasLogined(request.getSession())) {
    		// return "redirect:/user/login/form";	
            return "redirect:/user/login";		// login form 요청으로 redirect
        }
    	
		UserManager manager = UserManager.getInstance();
		String userId = request.getParameter("userId");
		
    	User user = null;
		try {
			user = manager.findUser(userId);	// 사용자 정보 검색
		} catch (UserNotFoundException e) {				
	        return "redirect:/user/list";
		}	
		
		request.setAttribute("user", user);		// 사용자 정보 저장			
		
		byte[] image = user.getImage();
		String extension = user.getImageExt();

        if (image != null && image.length > 0 && extension != null) {
        
            String mimeType = switch (extension.toLowerCase(Locale.ROOT)) {
                case "jpg", "jpeg" -> "image/jpeg";
                case "png" -> "image/png";
                case "gif" -> "image/gif";
                case "bmp" -> "image/bmp";
                default -> null;
            };
            if (mimeType != null) {
                request.setAttribute("ImageSrc", "data:" + mimeType + ";base64,"
                        + Base64.getEncoder().encodeToString(image));
            }
        }
		
		return "/user/view.jsp";				// 사용자 보기 화면으로 이동
    }
}
