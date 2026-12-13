<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 내 정보 설정</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="내 정보 설정" />
        <c:set var="ommBackPath" value="/user/menu" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">

<section class="omm-card omm-profile omm-profile-centered" aria-label="프로필 이미지">
    <c:choose>
        <c:when test="${not empty profileImageSources[sessionScope.userId]}"><img class="omm-profile-image" src="<c:out value='${profileImageSources[sessionScope.userId]}' />" alt="프로필 이미지"></c:when>
        <c:otherwise><span class="omm-avatar" aria-hidden="true"><svg class="omm-icon"><use href="<c:url value='/images/omm/icons.svg' />#user" /></svg></span><p class="omm-help">등록된 이미지가 없습니다.</p></c:otherwise>
    </c:choose>
    <strong><c:out value="${sessionScope.userId}" /></strong>
</section>
<form class="omm-card omm-card-padded omm-stack-lg" method="POST" action="<c:url value='/user/update' />">
    <div class="omm-field"><label class="omm-label" for="password">비밀번호</label><input class="omm-input" type="password" id="password" name="password" autocomplete="new-password"></div>
    <div class="omm-field"><label class="omm-label" for="age">나이</label><input class="omm-input" type="number" id="age" name="age" placeholder="나이" value="${age}" required></div>
    <div class="omm-field"><label class="omm-label" for="gender">성별</label><select class="omm-input" id="gender" name="gender" required><option value="M" ${gender == 'M' ? 'selected' : ''}>남자</option><option value="F" ${gender == 'F' ? 'selected' : ''}>여자</option></select></div>
    <button class="omm-button omm-button-primary omm-button-wide" type="submit">저장하기</button>
</form>
<a class="omm-text-link" href="<c:url value='/user/logout' />">로그아웃</a>
        </main>
        <c:set var="ommCurrentPage" value="my" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
