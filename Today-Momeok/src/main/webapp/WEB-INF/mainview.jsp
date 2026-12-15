<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 홈</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <header class="omm-header">
            <a class="omm-brand" href="<c:url value='/main' />" aria-label="오늘 뭐 먹지 홈">
                <img class="omm-brand-logo" src="<c:url value='/images/omm/rice-logo.svg' />" alt="">
                <span>오늘 뭐 먹지?</span>
            </a>
            <a class="omm-icon-button" href="<c:url value='/user/menu' />" aria-label="마이페이지">
                <c:set var="ommAvatarUserId" value="${sessionScope.userId}" />
                <c:set var="ommAvatarClass" value="omm-avatar-header" />
                <%@ include file="/WEB-INF/common/avatar.jspf" %>
            </a>
        </header>

        <main id="main-content" class="omm-main omm-stack-lg">

            <a class="omm-button omm-button-primary omm-button-wide omm-button-between" href="<c:url value='/group' />">
                <span>메뉴 추천받기</span>
                <svg class="omm-icon" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#arrow-right" /></svg>
            </a>

            <a class="omm-card omm-feature-link" href="<c:url value='/food/search' />">
                <svg class="omm-icon omm-text-primary" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#search" /></svg>
                <span class="omm-feature-copy"><strong>음식 찾기</strong><small>먹고 싶은 메뉴 탐색</small></span>
                <svg class="omm-icon omm-icon-small" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#chevron-right" /></svg>
            </a>
			
			<jsp:include page="recommendation/todayfood.jsp" />
			
            <p class="omm-tip">
                <svg class="omm-icon omm-icon-small" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#sparkle" /></svg>
                <span>취향이 모이면 추천이 더 맛있어져요.</span>
            </p>
        </main>
        
        <c:set var="ommCurrentPage" value="home" />
        
        
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
