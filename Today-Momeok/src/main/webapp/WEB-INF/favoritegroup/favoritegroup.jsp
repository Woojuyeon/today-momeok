<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>그룹 즐겨찾기</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
<div class="omm-app">
<main class="omm-main omm-stack-lg">
    <form class="omm-stack" method="get" action="<c:url value='/user/menu' />">
        <button class="omm-button omm-button-outline" type="submit">뒤로가기</button>
    </form>

    <h2>그룹 즐겨찾기</h2>
    <jsp:include page="favoritegrouplist.jsp" />

    <form class="omm-stack" method="get" action="<c:url value='/favoritegroup/create' />">
        <button class="omm-button omm-button-outline" type="submit">+ 추가하기</button>
    </form>
</main>
<c:set var="ommCurrentPage" value="my" />
<%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
</div>
</body>
</html>
