package controller.user;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import controller.Controller;
import controller.ImageUploadController;
import controller.ImageUploadController.UploadedImage;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import model.domain.User;
import model.service.UserManager;
import model.util.PasswordUtil;

public class UserSettingController implements Controller{

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response)	throws Exception {

    	HttpSession session = request.getSession(false);

        //로그인 여부 확인
        if (session == null || session.getAttribute("userId") == null) {
            return "redirect:/login";
        }

        String userId = (String) session.getAttribute("userId");

        UserManager userManager = UserManager.getInstance();

        //조회
        if (request.getMethod().equals("GET")) {
        	User user = userManager.getUser(userId);

            request.setAttribute("user", user);
            
            if(user != null) {
            	request.setAttribute("userName", user.getUserName());
            	request.setAttribute("password", user.getPassword());
            	request.setAttribute("age", user.getAge());
                request.setAttribute("gender", user.getGender());
                
                if (user.getImage() != null) {
                    String imageData = java.util.Base64.getEncoder()
                            .encodeToString(user.getImage());
                
                    request.setAttribute("imageData", imageData);
                    request.setAttribute("imageExt", user.getImageExt());
                }
            }

            return "/user/usersetting.jsp";
        }

        //회원정보 수정
        if (request.getMethod().equals("POST")) {

        	String userName = request.getParameter("userName");
            String password = request.getParameter("password");
            String age = request.getParameter("age");
            String gender = request.getParameter("gender");

            User user = new User();
            user.setUserId(userId);
            user.setUserName(userName);
            
            if (password != null && !password.trim().isEmpty()) {
                user.setPassword(PasswordUtil.hashPassword(password));
            }
            
            user.setAge(Integer.parseInt(age));
            user.setGender(gender);
            
            Part imagePart = ImageUploadController.getPart(request, "image");
            UploadedImage image = ImageUploadController.read(imagePart);
            
            if (image != null) {
                user.setImage(image.bytes());
                user.setImageExt(image.extension());
            }

            userManager.updateUser(userId, user);

            return "redirect:/user/menu";
        }

        return "/user/usersetting.jsp";
    }
}
