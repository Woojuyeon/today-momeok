<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 간편 선호도</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="간편 선호도" />
        <c:set var="ommBackPath" value="/user/menu" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
<div class="omm-page-heading"><h1>이 음식, 좋아하세요?</h1><p>선택하면 바로 저장돼요.</p></div>
<%@ include file="/WEB-INF/common/alerts.jspf" %>
<c:choose>
    <c:when test="${not empty food}">
        <article class="omm-card omm-recommendation" aria-labelledby="quick-food-name">
            <div class="omm-food-visual">
                <c:choose>
                    <c:when test="${not empty foodImageSource}"><img class="omm-food-image" src="<c:out value='${foodImageSource}' />" alt="<c:out value='${food.foodName}' />"></c:when>
                    <c:otherwise><img class="omm-food-placeholder" src="<c:url value='/images/omm/rice-bowl.svg' />" alt="등록된 음식 사진이 없어요."></c:otherwise>
                </c:choose>
            </div>
            <div class="omm-food-content omm-stack">
                <h2 id="quick-food-name"><c:out value="${food.foodName}" /></h2>
                <p class="omm-food-calories"><c:out value="${food.foodCalories}" /> kcal</p>
                <div class="omm-actions">
                    <form method="post" action="<c:url value='/preference/quick/like' />">
                        <input type="hidden" name="foodId" value="${food.foodId}">
                        <button class="omm-button omm-button-primary omm-button-wide" type="submit">좋아요</button>
                    </form>
                    <form method="post" action="<c:url value='/preference/quick/hate' />">
                        <input type="hidden" name="foodId" value="${food.foodId}">
                        <button class="omm-button omm-button-danger omm-button-wide" type="submit">싫어요</button>
                    </form>
                </div>
            </div>
        </article>
    </c:when>
    <c:when test="${empty errorMessage}"><section class="omm-card omm-empty-state"><img src="<c:url value='/images/omm/rice-logo.svg' />" alt=""><h2>새로 선택할 음식이 없어요.</h2></section></c:when>
</c:choose>
<a class="omm-button omm-button-outline omm-button-wide" href="<c:url value='/preference/quick' />">건너뛰기 / 다른 음식 보기</a>
        </main>
        <c:set var="ommCurrentPage" value="preference" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
