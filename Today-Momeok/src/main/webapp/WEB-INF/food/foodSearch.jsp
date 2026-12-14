<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 음식 찾기</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="음식 찾기" />
        <c:set var="ommBackPath" value="/main" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
<div class="omm-page-heading"><h1>음식 찾기</h1><p>오늘 먹고 싶은 메뉴를 만나보세요.</p></div>

<div class="omm-section-heading"><p class="omm-help">이름이나 카테고리로 찾아보세요.</p><a class="omm-button omm-button-outline omm-button-small" href="<c:url value='/food/createPage' />">음식 추가</a></div>
<c:set var="ommSearchAction" value="/food/search" />
<%@ include file="/WEB-INF/common/food-search-form.jspf" %>
<c:choose>
    <c:when test="${not empty requestScope.errorMessage}"><p class="omm-alert" role="alert"><c:out value="${requestScope.errorMessage}" /></p></c:when>
    <c:otherwise><jsp:include page="foodlist.jsp" /></c:otherwise>
</c:choose>
        </main>
        <c:set var="ommCurrentPage" value="food" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
