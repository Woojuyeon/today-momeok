<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 게스트 초대</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommGuestPageTitle" value="함께 먹기 초대" />
         <%@ include file="/WEB-INF/common/guest-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
            <div class="omm-page-heading">
                <h1><strong><c:out value="${empty hostName ? hostId : hostName}" /></strong>님과 함께 먹을 메뉴를 골라요</h1>
            </div>
            <c:url var="likeUrl" value="/group/guestmember/like"><c:param name="token" value="${token}" /></c:url>
            <c:url var="hateUrl" value="/group/guestmember/hate"><c:param name="token" value="${token}" /></c:url>
            <div class="omm-stack">
                <a class="omm-button omm-button-outline omm-button-between" href="<c:out value='${likeUrl}' />">
                    <span>음식 취향 선택</span>
                </a>
            </div>
            <%@ include file="/WEB-INF/common/alerts.jspf" %>
            <form class="omm-card omm-card-padded omm-stack" method="post" action="<c:url value='/group/guestmember/' />">
                <input type="hidden" name="token" value="<c:out value='${token}' />">
                <label class="omm-label" for="name">이름</label>
                <input class="omm-input" id="name" name="name" value="<c:out value='${param.name}' />" placeholder="이름을 입력해 주세요" required maxlength="20">
                <button class="omm-button omm-button-primary omm-button-wide" type="submit">참여하기</button>
            </form>
        </main>
    </div>
</body>
</html>
