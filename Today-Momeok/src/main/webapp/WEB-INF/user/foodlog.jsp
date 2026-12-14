<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>음식 먹은 내역</title>
</head>
<body>
    <a href="<c:url value='/user/menu' />">돌아가기</a>

    <main>
        <h1>음식 먹은 내역</h1>
        <c:choose>
            <c:when test="${empty foodLogList}">
                <p>등록된 식사 이력이 없습니다.</p>
            </c:when>
            <c:otherwise>
                <c:forEach var="log" items="${foodLogList}">
                    <article>
                        <p>먹은 날짜 : <fmt:formatDate value="${log.eatenDate}" pattern="M월 d일" /></p>
                        <p>같이 먹은 사람</p>
                        <ul>
                            <c:choose>
                                <c:when test="${not empty log.members}">
                                    <c:forEach var="member" items="${log.members}">
                                        <li><c:out value="${member}" /></li>
                                    </c:forEach>
                                </c:when>
                                <c:otherwise>
                                    <li>없음</li>
                                </c:otherwise>
                            </c:choose>
                        </ul>
                        <p>먹은 음식 : <c:choose><c:when test="${not empty log.foodName}"><c:out value="${log.foodName}" /></c:when><c:otherwise>음식 정보 없음</c:otherwise></c:choose></p>
                    </article>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </main>
</body>
</html>
