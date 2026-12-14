<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>그룹 즐겨찾기 만들기</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
<div class="omm-app">
<main class="omm-main omm-stack-lg">
    <form class="omm-stack" method="get" action="<c:url value='/favoritegroup' />">
        <button class="omm-button omm-button-outline" type="submit">뒤로가기</button>
    </form>

    <c:set var="members" value="${sessionScope.favoriteGroup.members}" scope="request" />
    <c:url var="removeMemberUrl" value="/favoritegroup/create/removemember" scope="request" />
    <c:url var="addMemberUrl" value="/favoritegroup/create/addmember" scope="request" />
    <jsp:include page="favoritegroupmember.jsp" />

    <form class="omm-stack" method="post" action="<c:url value='/favoritegroup/create' />">
        <button class="omm-button omm-button-outline" type="submit">그룹만들기</button>
    </form>
</main>
<c:set var="ommCurrentPage" value="my" />
<%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
</div>
</body>
</html>
