<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 새 음식 등록</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="새 음식 등록" />
        <c:set var="ommBackPath" value="/food/search" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
<div class="omm-page-heading"><h1>새 음식 등록</h1><p>다 함께 고를 수 있는 메뉴를 추가해 주세요.</p></div>

<%@ include file="/WEB-INF/common/alerts.jspf" %>

<form class="omm-card omm-card-padded omm-stack-lg" action="<c:url value='/food/create' />" method="POST" enctype="multipart/form-data">

    <div class="omm-field"><label class="omm-label" for="foodName">음식 이름</label><input class="omm-input" type="text" id="foodName" name="foodName" value="<c:out value='${foodName}' />" required></div>
    <div class="omm-field">
        <label class="omm-label" for="foodCategory">카테고리</label>
        <select class="omm-input" id="foodCategory" name="foodCategory" required>
            <option value="">카테고리 선택</option>
            <c:set var="ommSelectedCategory" value="${foodCategory}" />
            <%@ include file="/WEB-INF/common/food-category-options.jspf" %>
        </select>
    </div>
    <div class="omm-field"><label class="omm-label" for="foodCalorie">칼로리 (kcal)</label><input class="omm-input" type="number" id="foodCalorie" name="foodCalorie" value="<c:out value='${foodCalorie}' />" min="0" required></div>
    <div class="omm-field">
        <label class="omm-label" for="image">음식 사진 (선택)</label>
        <input class="omm-input" type="file" id="image" name="image" accept="image/jpeg,image/png,image/gif,image/bmp" aria-describedby="imageHint">
        <small id="imageHint" class="omm-help">JPEG·PNG·GIF·BMP, 최대 5 MB</small>
    </div>
    <button class="omm-button omm-button-primary omm-button-wide" type="submit">새 음식 등록</button>
</form>
<a class="omm-text-link" href="<c:url value='/food/createPage' />">입력 내용 초기화</a>
<a class="omm-text-link" href="<c:url value='/food/search' />">음식 목록으로</a>
        </main>
        <c:set var="ommCurrentPage" value="food" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
