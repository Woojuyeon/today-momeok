<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>그룹 즐겨찾기</title>
</head>
<body>
    <h1>그룹 즐겨찾기</h1>
    <a href="<c:url value='/group' />">돌아가기</a>

    <c:if test="${empty favoriteGroupList}">
        <p>즐겨찾기한 그룹이 없습니다.</p>
    </c:if>
    <c:forEach var="group" items="${favoriteGroupList}">
        <form method="post" action="<c:url value='/group/favoritegrouplist' />">
            <input type="hidden" name="groupId" value="<c:out value='${group.groupId}' />">
            <button type="submit"><c:forEach var="member" items="${group.members}" varStatus="status"><c:if test="${not status.first}">, </c:if><c:out value="${member.userName}" /></c:forEach></button>
        </form>
    </c:forEach>
</body>
</html>
