<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 그룹 즐겨찾기</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="그룹 즐겨찾기" />
        <c:set var="ommBackPath" value="/user/menu" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
<div class="omm-page-heading"><h1>그룹 즐겨찾기</h1><p>자주 함께 먹는 사람들을 한자리에.</p></div>

<%@ include file="/WEB-INF/favoritegroup/group-items.jspf" %>
<div class="omm-actions">
    <form method="get" action="<c:url value='/favoritegroup/create' />">
        <button class="omm-button omm-button-outline" type="submit">추가하기</button>
    </form>
    <button class="omm-button omm-button-primary" type="button" disabled>저장하기 (준비 중)</button>
</div>
        </main>
        <c:set var="ommCurrentPage" value="my" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
