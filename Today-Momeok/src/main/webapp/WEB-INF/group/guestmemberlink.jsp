<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 초대 링크</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>

</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="친구 초대하기" />
        <c:set var="ommBackPath" value="/group" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
            <section class="omm-card omm-card-padded omm-stack" aria-labelledby="invite-heading">
                <h2 id="invite-heading" class="omm-section-title">초대 링크</h2>
                <input class="omm-input" id="inviteUrl" type="text" readonly value="<c:out value='${inviteUrl}' />">
                <button class="omm-button omm-button-primary omm-button-wide" type="button" onclick="navigator.clipboard.writeText(document.getElementById('inviteUrl').value)">
                    <svg class="omm-icon omm-icon-small" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#link" /></svg>
                    링크 복사하기
                </button>
            </section>
        </main>
        <c:set var="ommCurrentPage" value="group" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
