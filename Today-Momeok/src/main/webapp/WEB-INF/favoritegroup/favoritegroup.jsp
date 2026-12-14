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
<h1 class="omm-section-title">그룹 즐겨찾기</h1>
<jsp:include page="favoritegrouplist.jsp" />
<form method="get" action="<c:url value='/favoritegroup/create' />">
    <button class="omm-button omm-button-primary omm-button-wide" type="submit">+ 추가하기</button>
</form>
<button class="omm-button omm-button-outline omm-button-wide" type="button" disabled>저장하기</button>
        </main>
        <c:set var="ommCurrentPage" value="my" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
