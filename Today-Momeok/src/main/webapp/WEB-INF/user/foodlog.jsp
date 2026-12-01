<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>식사 이력</title>
</head>
<body>
	<h3>음식 먹은 내역</h3>

	<c:choose>
	    <c:when test="${empty foodLogList}">
	        등록된 식사 이력이 없습니다.
	    </c:when>
	    
	    <c:otherwise>
	        <c:forEach var="log" items="${foodLogList}">
	            <div><b>먹은 날짜: ${log.eatenDate}</b></div>
	            <b>같이 먹은 사람</b>
	            <ul class="foodlog-members">
	                <c:choose>
	                    <c:when test="${not empty log.members}">
	                        <c:forEach var="member" items="${log.members}">
	                            <li>${member}</li>
	                        </c:forEach>
	                    </c:when>
	
	                    <c:otherwise>
	                        <li>없음</li>
	                    </c:otherwise>
	                </c:choose>
	            </ul>

	            <b>먹은 음식:</b>
	            
	            <c:choose>
	                <c:when test="${empty log.foodName}">
	                    음식 정보 없음
	                </c:when>
	                <c:otherwise>
	                    ${log.foodName}
	                </c:otherwise>
	            </c:choose>
	        </c:forEach>
	    </c:otherwise>
	</c:choose>
</body>
</html>