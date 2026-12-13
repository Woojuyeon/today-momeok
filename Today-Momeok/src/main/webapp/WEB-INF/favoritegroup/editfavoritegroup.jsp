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
    <c:set var="members" value="${sessionScope.editingFavoriteGroup.members}" scope="request" />
    <c:url var="addMemberUrl" value="/favoritegroup/edit/addmember" scope="request">
        <c:param name="groupId" value="${sessionScope.editingFavoriteGroup.groupId}" />
    </c:url>
    <c:url var="removeMemberUrl" value="/favoritegroup/edit/removemember" scope="request">
        <c:param name="groupId" value="${sessionScope.editingFavoriteGroup.groupId}" />
    </c:url>
    <jsp:include page="favoritegroupmember.jsp" />

    <form method="post" action="<c:url value='/favoritegroup/edit' />">
        <input type="hidden" name="groupId" value="${sessionScope.editingFavoriteGroup.groupId}">
        <button type="submit">저장하기</button>
    </form>
</body>
</html>
