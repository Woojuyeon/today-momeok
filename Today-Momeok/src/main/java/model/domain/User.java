package model.domain;

import java.io.Serializable;
import java.util.Arrays;

/**
 * 사용자 관리를 위해 필요한 도메인 클래스. USERINFO 테이블과 대응됨
 */
public class User implements Serializable {
	private static final long serialVersionUID = 1L;
	private String userId;
    private String password;
    private String userName;
    private String role;
    private int Age;
    private String gender;
    private byte[] image;
    private String imageExt;
    
    public User() {}
    
	public User(String userId, String password, String userName, String role, int age, String gender, byte[] image,
			String imageExt) {
		super();
		this.userId = userId;
		this.password = password;
		this.userName = userName;
		this.role = role;
		Age = age;
		this.gender = gender;
		this.image = image;
		this.imageExt = imageExt;
	}

	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public int getAge() {
		return Age;
	}
	public void setAge(int age) {
		Age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public byte[] getImage() {
		return image;
	}
	public void setImage(byte[] image) {
		this.image = image;
	}
	public String getImageExt() {
		return imageExt;
	}
	public void setImageExt(String imageExt) {
		this.imageExt = imageExt;
	}
	
	@Override
	public String toString() {
		return "User [userId=" + userId + ", password=" + password + ", userName=" + userName + ", role=" + role
				+ ", Age=" + Age + ", gender=" + gender + ", image=" + Arrays.toString(image) + ", imageExt=" + imageExt
				+ "]";
	}
    
	//
	public boolean matchPassword(String password) {
		if (password == null) {
			return false;
		}
		return this.password.equals(password);
	}
	
	public boolean isSameUser(String userid) {
        return this.userId.equals(userid);
    }
    
	/*
	private String userId;
	private String password;
	private String name;
	private String email;
	private String phone;
	private int commId;			// 커뮤니티 ID
	private String commName;	// 커뮤니티 이름
	private boolean chair;	// 커뮤니티 회장 여부
	
	public User() {}			// 기본 생성자
	
	public User(String userId, String password, String name, String email, String phone, int commId) {
		this.userId = userId;
		this.password = password;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.commId = commId;
	}
	
	public User(String userId, String password, String name, String email, String phone, int commId, String commName) {
		this(userId, password, name, email, phone, commId);
		this.commName = commName;
	}

	public User(String userId, String name, String email, String phone) {
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.phone = phone;		
	}
	
	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public String getUserName() {
		return getName();
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public int getCommId() {
		return commId;
	}

	public void setCommId(int commId) {
		this.commId = commId;
	}

	public String getCommName() {
		return commName;
	}

	public void setCommName(String commName) {
		this.commName = commName;
	}

	public boolean isChair() {
		return chair;
	}

	public void setChair(boolean isChair) {
		this.chair = isChair;
	}	
	
	// 비밀번호 검사 
	public boolean matchPassword(String password) {
		if (password == null) {
			return false;
		}
		return this.password.equals(password);
	}
	
	public boolean isSameUser(String userid) {
        return this.userId.equals(userid);
    }

	@Override
	public String toString() {
		return "User [userId=" + userId + ", password=" + password + ", name=" + name + ", email=" + email + ", phone="
				+ phone + ", commId=" + commId + "]";
	}
	*/
}
