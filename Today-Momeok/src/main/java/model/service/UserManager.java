package model.service;

import java.sql.SQLException;
import java.util.List;

import model.dao.UserDAO;
import model.domain.User;
import model.dto.UserDTO;
import model.util.PasswordUtil; 

/**
 * 사용자 관리 API를 사용하는 개발자들이 직접 접근하게 되는 클래스.
 * UserDAO와 CommunityDAO를 이용하여 데이터베이스 연동 및 처리 작업이 가능하도록 하며,
 * 데이터베이스의 데이터들을 이용하여 비지니스 로직을 수행하는 역할을 한다.
 * 비지니스 로직이 복잡한 경우에는 비지니스 로직만을 전담하는 클래스를 별도로 둘 수 있다.
 */
public class UserManager {
	private static UserManager userManager = new UserManager();
	private UserDAO userDAO;
	
	private UserManager() {
	    userDAO = new UserDAO();
	}
	
	public static UserManager getInstance() {
		return userManager;
	}

    public boolean isAdmin(String userId) {
        if (userId == null) {
            return false;
        }
        User user = userDAO.findById(userId);
        return user != null && "A".equals(user.getRole());
    }
	
	public User login(String userId, String password)
			throws SQLException, UserNotFoundException, PasswordMismatchException {

			User user = userDAO.login(userId, password);
			
			if(user == null) {
				throw new UserNotFoundException("아이디 또는 비밀번호가 일치하지 않습니다.");
			}
			
			 if (!PasswordUtil.checkPassword(password, user.getPassword())) {
			        throw new PasswordMismatchException(
			            "아이디 또는 비밀번호가 일치하지 않습니다."
			        );
			    }
			
			return user;
		}
	
	public User createUser(User user) throws SQLException, ExistingUserException {
		
		
		if (userDAO.findById(user.getUserId()) != null) {
			throw new ExistingUserException(user.getUserId() + "는 존재하는 아이디입니다.");
		}
		
		/*
		if (userDAO.existingUser(user.getUserId()) == true) {
			throw new ExistingUserException(user.getUserId() + "는 존재하는 아이디입니다.");
		}
		*/
		return userDAO.createUser(user);
	}
	
	public User findUser(String userId) throws SQLException, UserNotFoundException {
			User user = userDAO.findById(userId);
			
			if (user == null) {
				throw new UserNotFoundException(userId + "는 존재하지 않는 아이디입니다.");
			}		
			return user;
		}
	
	public User getUser(String userId) throws SQLException, ExistingUserException{
		User user = userDAO.findById(userId);
		
		return user;
	}

	public User updateUser(String userId, User user) throws SQLException, ExistingUserException{
		
		return userDAO.updateUser(userId, user);
	}
	
	
}
