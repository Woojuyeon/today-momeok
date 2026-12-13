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
            <jsp:include page="recommendation/todayfood.jsp" />

            <a class="omm-button omm-button-primary omm-button-wide omm-button-between" href="<c:url value='/group' />">
                <span>메뉴 추천받기</span>
                <svg class="omm-icon" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#arrow-right" /></svg>
            </a>

            <div class="omm-shortcuts">
                <a class="omm-card omm-shortcut" href="<c:url value='/group' />">
                    <svg class="omm-icon" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#users" /></svg>
                    <span>함께 먹기</span>
                    <small>우리 취향을 한자리에</small>
                </a>
                <a class="omm-card omm-shortcut" href="<c:url value='/food/search' />">
                    <svg class="omm-icon" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#search" /></svg>
                    <span>음식 찾기</span>
                    <small>먹고 싶은 메뉴 탐색</small>
                </a>
            </div>

            <section class="omm-stack" aria-labelledby="preference-heading">
                <h2 id="preference-heading" class="omm-section-title">내 입맛부터 알아볼까요?</h2>
                <a class="omm-card omm-feature-link" href="<c:url value='/preference/quick' />">
                    <svg class="omm-icon omm-text-primary" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#sparkle" /></svg>
                    <span class="omm-feature-copy"><strong>간편 선호도</strong><small>음식을 하나씩 보며 좋아요, 싫어요를 골라요.</small></span>
                    <svg class="omm-icon omm-icon-small" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#chevron-right" /></svg>
                </a>
                <a class="omm-card omm-feature-link" href="<c:url value='/preference/like' />">
                    <svg class="omm-icon omm-text-primary" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#heart" /></svg>
                    <span class="omm-feature-copy"><strong>내 음식 취향</strong><small>좋아하는 음식을 알려주세요.</small></span>
                    <svg class="omm-icon omm-icon-small" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#chevron-right" /></svg>
                </a>
            </section>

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
