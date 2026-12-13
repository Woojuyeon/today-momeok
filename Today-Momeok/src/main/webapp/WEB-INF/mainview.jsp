<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>메인</title>
</head>
<body>
	<table>
		<tr>
			<td></td>
			<td>
				<button onclick="location.href='<c:url value='/user/menu' />'">${sessionScope.userId}</button>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				<button onclick="location.href='<c:url value='/group' />'">음식 추천받기</button>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				<button onclick="location.href='<c:url value='/food/search' />'">음식 검색하기</button>
			</td>
		</tr>
	</table>
	<c:url var="homeQuickPreferenceUrl" value="/preference/quick"><c:param name="from" value="/main" /></c:url>
	<p><a href="${homeQuickPreferenceUrl}">간편 선호도</a></p>
</body>
</html>
