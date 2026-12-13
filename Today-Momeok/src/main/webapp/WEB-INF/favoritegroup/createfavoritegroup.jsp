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
    <c:url var="addMemberUrl" value="/favoritegroup/create/addmember" scope="request" />
    <jsp:include page="favoritegroupmember.jsp" />

    <form method="post" action="<c:url value='/favoritegroup/create' />">
        <button type="submit">그룹만들기</button>
    </form>
</body>
</html>
