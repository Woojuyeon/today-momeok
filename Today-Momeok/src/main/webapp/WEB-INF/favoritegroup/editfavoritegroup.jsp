<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 즐겨찾는 그룹 수정</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="즐겨찾는 그룹 수정" />
        <c:set var="ommBackPath" value="/favoritegroup" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">

<section class="omm-card omm-empty-state"><img src="<c:url value='/images/omm/rice-logo.svg' />" alt=""><h2>조금만 기다려 주세요</h2><p>그룹 수정 기능을 준비 중이에요.</p><a class="omm-button omm-button-outline" href="<c:url value='/favoritegroup' />">즐겨찾기 목록으로</a></section>
        </main>
        <c:set var="ommCurrentPage" value="my" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
