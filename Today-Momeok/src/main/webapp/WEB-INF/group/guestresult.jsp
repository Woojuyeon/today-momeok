<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 참여 완료</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <div class="omm-app">
        <c:set var="ommGuestPageTitle" value="참여 완료" />
        <%@ include file="/WEB-INF/common/guest-header.jspf" %>
        <main class="omm-main omm-stack-lg">
            <section class="omm-card omm-empty-state" role="status">
                <img src="<c:url value='/images/omm/rice-logo.svg' />" alt="">
                <span class="omm-badge omm-badge-solid">참여 완료</span>
                <h1>음식 취향을 전달했어요!</h1>
                <p><strong><c:out value="${empty hostName ? hostId : hostName}" /></strong>님이 함께 먹을 메뉴를 추천받을 수 있어요.</p>
                <p>이제 이 창을 닫아도 괜찮아요.</p>
            </section>
        </main>
    </div>
</body>
</html>
