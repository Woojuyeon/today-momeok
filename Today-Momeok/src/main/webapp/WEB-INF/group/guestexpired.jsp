<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 초대 링크 확인</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <div class="omm-app">
        <c:set var="ommGuestPageTitle" value="초대 링크 확인" />
        <%@ include file="/WEB-INF/common/guest-header.jspf" %>
        <main class="omm-main omm-stack-lg">
            <section class="omm-card omm-empty-state" role="alert">
                <img src="<c:url value='/images/omm/rice-bowl.svg' />" alt="">
                <h1>초대 링크를 확인해 주세요</h1>
                <p>초대가 만료되었거나 유효하지 않은 링크예요.</p>
                <p>초대한 친구에게 새 링크를 요청해 주세요.</p>
            </section>
        </main>
    </div>
</body>
</html>
