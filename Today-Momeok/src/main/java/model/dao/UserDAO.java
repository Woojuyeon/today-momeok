package model.dao;

import java.sql.*;

import model.util.JDBCUtil;
import model.domain.User;

public class UserDAO {
    //회원가입
    public User createUser(User user) { // userId, password, name
        JDBCUtil jdbcUtil = new JDBCUtil();
        
        String query = "INSERT INTO USERS "
                + "(user_id, user_pw, user_name, user_age, user_gender, user_image, user_image_ext) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try {
            jdbcUtil.setSqlAndParameters(query, 
            		new Object[] {user.getUserId(), user.getPassword(), user.getUserName(), user.getAge(), user.getGender(), user.getImage(), user.getImageExt()});
            
            jdbcUtil.executeUpdate();
            jdbcUtil.commit();
        
        }catch(Exception e) {
            e.printStackTrace();
            jdbcUtil.rollback();
           
        }finally {
            jdbcUtil.close();
        }
        
        return user;
    }
    
    //로그인
    public User login(String userId, String password) {
        JDBCUtil jdbcUtil = new JDBCUtil();
        
        String query = "SELECT user_id, user_pw "
                + "FROM USERS "
                + "WHERE user_id = ? AND user_pw = ?";
        
        try {
            jdbcUtil.setSqlAndParameters(query, new Object[] {userId, password});
            
            ResultSet rs = null;
            rs = jdbcUtil.executeQuery();
            
            if (rs.next()) {
            	User user = new User();

                user.setUserId(rs.getString("user_id"));
                user.setPassword(rs.getString("user_pw"));

                return user;
            }
            
        }catch(Exception e) {
            e.printStackTrace();
           
        }finally {
            jdbcUtil.close();
        }
        
        return null;
    }
    
    public User updateUser(String userId, User user) {
        JDBCUtil jdbcUtil = new JDBCUtil();
        
        String query = "UPDATE USERS "
                + "SET user_pw = ?, user_age = ?, user_gender = ? "
                + "WHERE user_id = ?";
        
        try {
            jdbcUtil.setSqlAndParameters(query, new Object[] {user.getPassword(), user.getAge(), user.getGender(), userId});
            jdbcUtil.executeUpdate();
            
            jdbcUtil.commit();//커밋

        } catch (Exception e) {
            e.printStackTrace();
            jdbcUtil.rollback();//롤백

        } finally {
            jdbcUtil.close();
        }
        
        return user;
    }
    
    public User findById(String userId) {
    	User user = null;	
    	JDBCUtil jdbcUtil = new JDBCUtil();
    	
    	String query = "SELECT user_id, user_pw, user_name, user_role, user_age, user_gender, user_image, user_image_ext "
                + "FROM USERS "
                + "WHERE user_id = ?";
    	
    	try {
    		jdbcUtil.setSqlAndParameters(query, new Object[] {userId});
    		jdbcUtil.executeQuery();
    		
    		
    		ResultSet rs = null;
            rs = jdbcUtil.executeQuery();
            
            if (rs.next()) {
            	user = new User();
            	
            	user.setUserId(rs.getString("user_id"));
            	user.setPassword(rs.getString("user_pw"));
            	user.setUserName(rs.getString("user_name"));
            	user.setRole(rs.getString("user_role"));
            	user.setGender(rs.getString("user_gender"));
            	user.setImage(rs.getBytes("user_image"));
            	user.setImageExt(rs.getString("user_image_ext"));
            	
            	return user;
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            jdbcUtil.close();
        }
    	return user;
    }
    
    

}
