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
                <h1>함께 먹을 메뉴를 골라요</h1>
                <p><strong><c:out value="${empty hostName ? hostId : hostName}" /></strong>님이 초대했어요. 좋아하는 음식과 싫어하는 음식을 알려 주세요.</p>
            </div>
            <c:url var="likeUrl" value="/group/guestmember/like"><c:param name="token" value="${token}" /></c:url>
            <c:url var="hateUrl" value="/group/guestmember/hate"><c:param name="token" value="${token}" /></c:url>
            <div class="omm-stack">
                <a class="omm-button omm-button-outline omm-button-between" href="<c:out value='${likeUrl}' />">
                    <span>좋아하는 음식</span><span class="omm-badge"><c:out value="${likeCount}" />개</span>
                </a>
                <a class="omm-button omm-button-outline omm-button-between" href="<c:out value='${hateUrl}' />">
                    <span>싫어하는 음식</span><span class="omm-badge"><c:out value="${hateCount}" />개</span>
                </a>
            </div>
            <%@ include file="/WEB-INF/common/alerts.jspf" %>
            <form class="omm-card omm-card-padded omm-stack" method="post" action="<c:url value='/group/guestmember/' />">
                <input type="hidden" name="token" value="<c:out value='${token}' />">
                <label class="omm-label" for="name">함께 먹을 때 사용할 이름</label>
                <input class="omm-input" id="name" name="name" value="<c:out value='${param.name}' />" placeholder="이름을 입력해 주세요" required maxlength="20">
                <p class="omm-help">음식 취향을 고른 뒤 이름을 입력하고 저장해 주세요.</p>
                <button class="omm-button omm-button-primary omm-button-wide" type="submit">취향 저장하고 참여하기</button>
            </form>
        </main>
    </div>
</body>
</html>
