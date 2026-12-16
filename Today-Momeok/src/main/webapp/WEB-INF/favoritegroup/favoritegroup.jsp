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
	<header class="omm-header omm-header-centered">
            <a class="omm-icon-button omm-icon-button-plain" href="<c:url value='/user/menu' />" aria-label="사용자 메뉴로 돌아가기">
                <svg class="omm-icon" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#arrow-left" /></svg>
            </a>
            <p class="omm-header-title">그룹 즐겨찾기</p>
            <img class="omm-header-mark" src="<c:url value='/images/omm/rice-logo.svg' />" alt="">
    </header>
<main class="omm-main omm-stack-lg">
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
