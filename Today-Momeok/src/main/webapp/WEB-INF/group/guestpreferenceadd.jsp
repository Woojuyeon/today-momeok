<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | <c:out value="${title}" /> 추가</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app omm-app-with-guest-dock">
        <c:url var="backUrl" value="/group/guestmember/${kind}"><c:param name="token" value="${token}" /></c:url>
        <c:url var="saveUrl" value="/group/guestmember/${kind}/save" />
        <c:set var="ommGuestPageTitle" value="음식 추가하기" />
        <c:set var="ommGuestBackUrl" value="${backUrl}" />
        <%@ include file="/WEB-INF/common/guest-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
            <div class="omm-page-heading"><h1><c:out value="${title}" /> 추가</h1><p>마음에 맞는 음식을 여러 개 선택해 주세요.</p></div>
            <c:set var="ommSearchAction" value="/group/guestmember/${kind}/add" />
            <c:set var="ommSearchToken" value="${token}" />
            <%@ include file="/WEB-INF/common/food-search-form.jspf" %>
            <%@ include file="/WEB-INF/common/alerts.jspf" %>
            <c:choose>
                <c:when test="${empty foods}">
                    <section class="omm-card omm-empty-state">
                        <img src="<c:url value='/images/omm/rice-bowl.svg' />" alt="">
                        <h2>추가할 음식이 없어요</h2><p>이미 선택한 음식은 제외했어요. 검색 조건을 바꿔보세요.</p>
                    </section>
                </c:when>
                <c:otherwise>
                    <form id="omm-guest-preference-add-form" class="omm-stack-lg" action="<c:out value='${saveUrl}' />" method="post">
                        <input type="hidden" name="token" value="<c:out value='${token}' />">
                        <input type="hidden" name="foodName" value="<c:out value='${param.foodName}' />">
                        <input type="hidden" name="foodCategory" value="<c:out value='${param.foodCategory}' />">
                        <%@ include file="/WEB-INF/common/preference-food-choices.jspf" %>
                    </form>
                </c:otherwise>
            </c:choose>
        </main>
        <c:if test="${not empty foods}">
            <div class="omm-bottom-dock">
                <div class="omm-action-bar">
                    <button class="omm-button omm-button-primary omm-button-wide" type="submit" form="omm-guest-preference-add-form">선택한 음식 추가</button>
                </div>
            </div>
        </c:if>
    </div>
</body>
</html>
