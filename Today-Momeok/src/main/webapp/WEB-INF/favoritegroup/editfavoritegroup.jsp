<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>그룹 즐겨찾기 편집</title>
</head>
<body>
    <form method="get" action="<c:url value='/favoritegroup' />">
        <button type="submit">뒤로가기</button>
    </form>

    <h2>그룹 즐겨찾기 편집</h2>
    <p>같이 먹을 사람</p>
    <ul>
        <c:forEach var="member" items="${requestScope.favoriteGroup.members}">
            <li>
                이름: <c:out value="${member.userName}" />
                아이디: <c:out value="${member.userId}" />
                <c:if test="${member.userId ne sessionScope.userId}">
                    <button type="button" disabled>삭제</button>
                </c:if>
            </li>
        </c:forEach>
    </ul>

    <label for="userName">회원 이름</label>
    <input type="search" id="userName" name="userName" disabled>
    <button type="button" disabled>검색</button>
    <button type="button" disabled>저장하기</button>
</body>
</html>
