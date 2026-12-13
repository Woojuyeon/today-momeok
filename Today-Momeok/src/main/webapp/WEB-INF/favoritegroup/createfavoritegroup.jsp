<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>그룹 즐겨찾기 만들기</title>
</head>
<body>
    <form method="get" action="<c:url value='/favoritegroup' />">
        <button type="submit">뒤로가기</button>
    </form>

    <c:set var="members" value="${sessionScope.favoriteGroup.members}" scope="request" />
    <c:url var="removeMemberUrl" value="/favoritegroup/create/removemember" scope="request" />
    <jsp:include page="favoritegroupmember.jsp" />

    <c:url var="addMemberUrl" value="/favoritegroup/create/addmember" />
    <form method="post" action="${addMemberUrl}">
        <label for="userName">회원 이름</label>
        <input type="search" id="userName" name="userName" value="<c:out value='${searchName}' />" required>
        <button type="submit">검색</button>
    </form>

    <c:if test="${not empty errorMessage}">
        <p role="alert"><c:out value="${errorMessage}" /></p>
    </c:if>

    <c:if test="${not empty searchResults}">
        <form method="post" action="${addMemberUrl}">
            <input type="hidden" name="userName" value="<c:out value='${searchName}' />">
            <table>
                <caption>회원 검색 결과</caption>
                <thead>
                    <tr><th>아이디</th><th>이름</th><th>그룹 추가</th></tr>
                </thead>
                <tbody>
                    <c:forEach var="user" items="${searchResults}">
                        <tr>
                            <td><c:out value="${user.userId}" /></td>
                            <td><c:out value="${user.userName}" /></td>
                            <td><button type="submit" name="userId" value="<c:out value='${user.userId}' />">추가</button></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </form>
    </c:if>

    <form method="post" action="<c:url value='/favoritegroup/create' />">
        <button type="submit">그룹만들기</button>
    </form>
</body>
</html>
