<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 초대 링크</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
    <script src="<c:url value='/js/guest-invitation.js' />" defer></script>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="친구 초대하기" />
        <c:set var="ommBackPath" value="/group" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
            <section class="omm-card omm-empty-state">
                <img src="<c:url value='/images/omm/rice-logo.svg' />" alt="">
                <h1>함께 먹을 친구를 초대해요</h1>
                <p>링크를 받은 친구는 회원가입 없이 음식 취향을 알려줄 수 있어요.</p>
            </section>
            <section class="omm-card omm-card-padded omm-stack" aria-labelledby="invite-heading">
                <h2 id="invite-heading" class="omm-section-title">초대 링크</h2>
                <label class="omm-help" for="inviteUrl">친구에게 보낼 링크</label>
                <input class="omm-input" id="inviteUrl" type="text" readonly value="<c:out value='${inviteUrl}' />">
                <button class="omm-button omm-button-primary omm-button-wide" type="button" data-copy-invitation>
                    <svg class="omm-icon omm-icon-small" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#link" /></svg>
                    링크 복사하기
                </button>
                <p class="omm-help" id="invite-copy-status" role="status" aria-live="polite">링크를 복사해서 친구에게 보내 주세요.</p>
                <p class="omm-help">로그아웃하거나 초대가 만료되면 새 링크를 보내 주세요.</p>
            </section>
            <a class="omm-button omm-button-outline omm-button-wide" href="<c:url value='/group' />">멤버 목록으로 돌아가기</a>
        </main>
        <c:set var="ommCurrentPage" value="group" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
