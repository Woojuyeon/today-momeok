<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 음식 상세</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="음식 상세" />
        <c:set var="ommBackPath" value="${closePath}" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">

<article class="omm-card omm-recommendation">
    <div class="omm-food-visual">
        <c:choose>
            <c:when test="${not empty foodImageSrc}"><img class="omm-food-image" src="<c:out value='${foodImageSrc}' />" alt="<c:out value='${food.foodName}' />"></c:when>
            <c:otherwise><img class="omm-food-placeholder" src="<c:url value='/images/omm/rice-bowl.svg' />" alt="음식 사진 대신 표시한 밥그릇 일러스트"></c:otherwise>
        </c:choose>
    </div>
    <div class="omm-food-content omm-stack">
        <div class="omm-food-title-row"><h1><c:out value="${food.foodName}" /></h1><span class="omm-badge"><c:set var="ommCategory" value="${food.foodCategory}" /><%@ include file="/WEB-INF/common/food-category-label.jspf" %></span></div>
        <p class="omm-food-calories"><c:out value="${food.foodCalories}" /> kcal</p>
    </div>
</article>
<form action="<c:url value='${closePath}' />" method="get">
    <c:if test="${closePath eq '/like' or closePath eq '/hate'}">
        <input type="hidden" name="foodName" value="<c:out value='${param.foodName}' />">
        <input type="hidden" name="foodCategory" value="<c:out value='${param.foodCategory}' />">
    </c:if>
    <button class="omm-button omm-button-outline omm-button-wide" type="submit">목록으로 돌아가기</button>
</form>
        </main>
        <c:set var="ommCurrentPage" value="food" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
