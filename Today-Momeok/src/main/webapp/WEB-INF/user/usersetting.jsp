<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>사용자 설정</title>
</head>
<body>
	<table>
		<tr>
			<td>
				<button onclick="location.href='<c:url value='/user/menu' />'">뒤로가기</button>
			</td>	
			<td>
				<button type="button" onclick="location.href='<c:url value="/user/logout"/>'">로그아웃</button>
			</td>
		</tr>
	</table>
	<div>
	<form method="POST" action="<c:url value='/user/update'/>">
		<table>
			<tr>
				<th>비밀번호: </th>
				<td>
					<input type="password" name="password">
				</td>
			</tr>
			<tr>
				<th>나이: </th>
				<td>
					<input type="number" name="age" placeholder="나이" value="${user.age}" required>
				</td>
			</tr>
			<tr>
				<th>성별: </th>
				<td>
					<select name="gender" required>
		                <option value="M" ${user.gender == 'M' ? 'selected' : ''}>남자</option>
		                <option value="F"${user.gender == 'F' ? 'selected' : ''}>여자</option>
		            </select>
				</td>
			</tr>
			<tr>
			<td>
				<img src="data:image/${imageExt};base64,${imageData}" alt="프로필 사진" width="320" height="320">
			</td>
		</tr>
		</table>

        <button type="submit" class="save">저장하기</button>

    </form>
	</div>
</body>
</html>