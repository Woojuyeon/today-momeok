<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 좋아하는 음식 추가</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app omm-app-with-dock">
        <c:set var="ommPageTitle" value="좋아하는 음식 추가" />
        <c:set var="ommBackPath" value="/like" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
<div class="omm-page-heading"><h1>좋아하는 음식 추가</h1></div>

<p class="omm-tip">목록에서 음식을 여러 개 선택해 한 번에 추가할 수 있어요.</p>
<c:set var="ommSearchAction" value="/like/add" />
<%@ include file="/WEB-INF/common/food-search-form.jspf" %>
<%@ include file="/WEB-INF/common/alerts.jspf" %>
<c:choose>
    <c:when test="${empty foods}"><section class="omm-card omm-empty-state"><img src="<c:url value='/images/omm/rice-logo.svg' />" alt=""><h2>추가할 음식이 없어요</h2><p>검색 조건을 바꿔서 다시 찾아보세요.</p></section></c:when>
    <c:otherwise>
        <form id="omm-preference-add-form" class="omm-stack-lg" action="<c:url value='/preference/like/add' />" method="post">
            <input type="hidden" name="foodName" value="<c:out value='${param.foodName}' />">
            <input type="hidden" name="foodCategory" value="<c:out value='${param.foodCategory}' />">
            <%@ include file="/WEB-INF/common/preference-food-choices.jspf" %>
        </form>
    </c:otherwise>
</c:choose>
        </main>
        <div class="omm-bottom-dock">
            <c:if test="${not empty foods}">
                <div class="omm-action-bar">
                    <button class="omm-button omm-button-primary omm-button-wide" type="submit" form="omm-preference-add-form">선택한 음식 추가</button>
                </div>
            </c:if>
            <c:set var="ommCurrentPage" value="preference" />
            <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
        </div>
    </div>
</body>
</html>
