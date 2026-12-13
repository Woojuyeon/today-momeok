<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 마이페이지</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="마이페이지" />
        <c:set var="ommBackPath" value="/main" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">

<section class="omm-card omm-profile">
    <c:set var="ommAvatarUserId" value="${sessionScope.userId}" />
    <c:set var="ommAvatarClass" value="" />
    <%@ include file="/WEB-INF/common/avatar.jspf" %>
    <div class="omm-stack"><p class="omm-eyebrow">오늘도 맛있는 하루</p><h2><c:out value="${sessionScope.userId}" /> 님</h2><p class="omm-help">나의 취향과 식사 기록을 모아봐요.</p></div>
</section>
<div class="omm-menu-list">
    <a href="<c:url value='/preference/quick' />"><svg class="omm-icon" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#sparkle" /></svg><span>간편 선호도</span><span aria-hidden="true">›</span></a>
    <a href="<c:url value='/user/view' />"><svg class="omm-icon" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#user" /></svg><span>내 정보 설정</span><span aria-hidden="true">›</span></a>
    <a href="<c:url value='/like' />"><svg class="omm-icon" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#heart" /></svg><span>좋아하는 음식</span><span aria-hidden="true">›</span></a>
    <a href="<c:url value='/hate' />"><svg class="omm-icon" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#heart" /></svg><span>싫어하는 음식</span><span aria-hidden="true">›</span></a>
    <a href="<c:url value='/favoritegroup' />"><svg class="omm-icon" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#users" /></svg><span>그룹 즐겨찾기</span><span aria-hidden="true">›</span></a>
    <a href="<c:url value='/user/foodlog' />"><svg class="omm-icon" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#home" /></svg><span>음식 기록</span><span aria-hidden="true">›</span></a>
</div>
        </main>
        <c:set var="ommCurrentPage" value="my" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
