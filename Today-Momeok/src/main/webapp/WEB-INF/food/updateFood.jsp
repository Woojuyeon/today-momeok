<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 음식 정보 수정</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="음식 정보 수정" />
        <c:set var="ommBackPath" value="/food/search" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
<div class="omm-page-heading"><h1>음식 정보 수정</h1><p>메뉴 정보를 수정해 주세요.</p></div>

<%@ include file="/WEB-INF/common/alerts.jspf" %>
<c:if test="${not empty food}">
<form class="omm-card omm-card-padded omm-stack-lg" action="<c:url value='/food/update' />" method="POST" enctype="multipart/form-data">
    <input type="hidden" name="foodId" value="${food.foodId}">
    <div class="omm-field"><label class="omm-label" for="foodName">음식 이름</label><input class="omm-input" type="text" id="foodName" name="foodName" value="<c:out value='${food.foodName}' />" required></div>
    <div class="omm-field">
        <label class="omm-label" for="foodCategory">카테고리</label>
        <select class="omm-input" id="foodCategory" name="foodCategory" required>

            <c:set var="ommSelectedCategory" value="${food.foodCategory}" />
            <%@ include file="/WEB-INF/common/food-category-options.jspf" %>
        </select>
    </div>
    <div class="omm-field"><label class="omm-label" for="foodCalorie">칼로리 (kcal)</label><input class="omm-input" type="number" id="foodCalorie" name="foodCalorie" value="<c:out value='${food.foodCalories}' />" min="0" required></div>
    <div class="omm-field">
        <label class="omm-label" for="image">새 음식 사진 (선택)</label>
        <input class="omm-input" type="file" id="image" name="image" accept="image/jpeg,image/png,image/gif,image/bmp" aria-describedby="imageHint">
        <small id="imageHint" class="omm-help">JPEG·PNG·GIF·BMP, 최대 5 MB · 선택하지 않으면 기존 사진을 유지합니다.</small>
    </div>
    <button class="omm-button omm-button-primary omm-button-wide" type="submit">음식 수정</button>
</form>
</c:if>
<a class="omm-text-link" href="<c:url value='/food/search' />">음식 목록으로</a>
        </main>
        <c:set var="ommCurrentPage" value="food" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
