<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 좋아하는 음식</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="좋아하는 음식" />
        <c:set var="ommBackPath" value="/user/menu" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
<div class="omm-page-heading"><h1>좋아하는 음식</h1><p>입맛을 알려주면 추천이 더 맛있어져요.</p></div>

<nav class="omm-tabs" aria-label="음식 취향 구분"><a href="<c:url value='/like' />" class="is-active" aria-current="page">좋아하는 음식</a><a href="<c:url value='/hate' />">싫어하는 음식</a></nav>
<a class="omm-button omm-button-outline omm-button-wide" href="<c:url value='/like/add' />">좋아하는 음식 추가하기</a>
<c:url var="likeQuickPreferenceUrl" value="/preference/quick"><c:param name="from" value="/preference/like" /></c:url>
<a class="omm-button omm-button-primary omm-button-wide" href="${likeQuickPreferenceUrl}">간편 선호도로 취향 고르기</a>
<c:set var="ommSearchAction" value="/like" />
<%@ include file="/WEB-INF/common/food-search-form.jspf" %>
<%@ include file="/WEB-INF/common/alerts.jspf" %>
<c:choose>
    <c:when test="${empty foods}"><section class="omm-card omm-empty-state"><img src="<c:url value='/images/omm/rice-logo.svg' />" alt=""><h2>표시할 음식이 없어요</h2><p>좋아하는 음식을 추가하거나 검색 조건을 바꿔보세요.</p></section></c:when>
    <c:otherwise>
        <ul class="omm-stack">
            <c:forEach var="food" items="${foods}">
                <li class="omm-card omm-card-padded">
                    <form class="omm-preference-row" action="<c:url value='/preference/like/delete' />" method="post">
                        <input type="hidden" name="foodId" value="${food.foodId}">
                        <c:url var="foodDetailUrl" value="/food/detail"><c:param name="foodId" value="${food.foodId}" /><c:param name="from" value="like" /><c:param name="foodName" value="${param.foodName}" /><c:param name="foodCategory" value="${param.foodCategory}" /></c:url>
                        <a class="omm-preference-name" href="${foodDetailUrl}"><strong><c:out value="${food.foodName}" /></strong><small>자세히 보기 ›</small></a>
                        <button class="omm-button omm-button-danger omm-button-small" type="submit" aria-label="<c:out value='${food.foodName}' /> 삭제">삭제</button>
                    </form>
                </li>
            </c:forEach>
        </ul>
    </c:otherwise>
</c:choose>
        </main>
        <c:set var="ommCurrentPage" value="preference" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
