<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | <c:out value="${title}" /></title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:url var="backUrl" value="/group/guestmember/"><c:param name="token" value="${token}" /></c:url>
        <c:url var="addUrl" value="/group/guestmember/${kind}/add"><c:param name="token" value="${token}" /></c:url>
        <c:url var="deleteUrl" value="/group/guestmember/${kind}/delete" />
        <c:url var="likeUrl" value="/group/guestmember/like"><c:param name="token" value="${token}" /></c:url>
        <c:url var="hateUrl" value="/group/guestmember/hate"><c:param name="token" value="${token}" /></c:url>
        <c:set var="ommGuestPageTitle" value="음식 취향 선택" />
        <c:set var="ommGuestBackUrl" value="${backUrl}" />
        <%@ include file="/WEB-INF/common/guest-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
            <div class="omm-page-heading"><h1><c:out value="${title}" /></h1><p>함께 먹을 메뉴를 고를 때 반영할게요.</p></div>
            <nav class="omm-tabs" aria-label="음식 취향 구분">
                <a href="<c:out value='${likeUrl}' />" class="${kind eq 'like' ? 'is-active' : ''}" <c:if test="${kind eq 'like'}">aria-current="page"</c:if>>좋아하는 음식</a>
                <a href="<c:out value='${hateUrl}' />" class="${kind eq 'hate' ? 'is-active' : ''}" <c:if test="${kind eq 'hate'}">aria-current="page"</c:if>>싫어하는 음식</a>
            </nav>
            <a class="omm-button omm-button-outline omm-button-wide" href="<c:out value='${addUrl}' />">음식 추가하기</a>
            <c:set var="ommSearchAction" value="/group/guestmember/${kind}" />
            <c:set var="ommSearchToken" value="${token}" />
            <%@ include file="/WEB-INF/common/food-search-form.jspf" %>
            <%@ include file="/WEB-INF/common/alerts.jspf" %>
            <c:choose>
                <c:when test="${empty foods}">
                    <section class="omm-card omm-empty-state">
                        <img src="<c:url value='/images/omm/rice-bowl.svg' />" alt="">
                        <h2>표시할 음식이 없어요</h2><p>음식을 추가하거나 검색 조건을 바꿔보세요.</p>
                    </section>
                </c:when>
                <c:otherwise>
                    <ul class="omm-stack">
                        <c:forEach var="food" items="${foods}">
                            <li class="omm-card omm-card-padded">
                                <form class="omm-preference-row" action="<c:out value='${deleteUrl}' />" method="post">
                                    <input type="hidden" name="token" value="<c:out value='${token}' />">
                                    <input type="hidden" name="foodId" value="${food.foodId}">
                                    <span class="omm-preference-name"><strong><c:out value="${food.foodName}" /></strong></span>
                                    <button class="omm-button omm-button-danger omm-button-small" type="submit" aria-label="<c:out value='${food.foodName}' /> 삭제">삭제</button>
                                </form>
                            </li>
                        </c:forEach>
                    </ul>
                </c:otherwise>
            </c:choose>
            <a class="omm-text-link" href="<c:out value='${backUrl}' />">선택 완료하고 돌아가기</a>
        </main>
    </div>
</body>
</html>
