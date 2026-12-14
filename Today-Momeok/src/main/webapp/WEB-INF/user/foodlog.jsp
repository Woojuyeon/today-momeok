<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<fmt:setLocale value="ko_KR" scope="page" />
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 음식 기록</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="음식 기록" />
        <c:set var="ommBackPath" value="/user/menu" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
<div class="omm-page-heading"><h1>음식 기록</h1><p>함께 먹은 맛있는 순간을 모아봐요.</p></div>

<c:choose>
    <c:when test="${empty foodLogList}">
        <section class="omm-card omm-empty-state"><img src="<c:url value='/images/omm/rice-logo.svg' />" alt=""><h2>아직 식사 기록이 없어요</h2><p>기록한 한 끼를 여기서 모아볼 수 있어요.</p><a class="omm-button omm-button-outline" href="<c:url value='/group' />">오늘의 메뉴 추천받기</a></section>
    </c:when>
    <c:otherwise>
        <div class="omm-stack">
            <c:forEach var="log" items="${foodLogList}">
                <article class="omm-card omm-card-padded omm-stack">
                    <p class="omm-eyebrow">먹은 날짜 · <fmt:formatDate value="${log.eatenDate}" pattern="M월 d일" timeZone="Asia/Seoul" /></p>
                    <h2 class="omm-section-title"><c:out value="${empty log.foodName ? '음식 정보 없음' : log.foodName}" /></h2>
                    <p class="omm-help">같이 먹은 사람</p>
                    <ul class="omm-chips">
                        <c:choose>
                            <c:when test="${not empty log.members}"><c:forEach var="member" items="${log.members}"><li class="omm-badge"><c:out value="${member}" /></li></c:forEach></c:when>
                            <c:otherwise><li class="omm-help">없음</li></c:otherwise>
                        </c:choose>
                    </ul>
                </article>
            </c:forEach>
        </div>
    </c:otherwise>
</c:choose>
        </main>
        <c:set var="ommCurrentPage" value="my" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
