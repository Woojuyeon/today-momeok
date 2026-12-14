<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 그룹 즐겨찾기 만들기</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <header class="omm-header omm-header-centered">
            <a class="omm-icon-button omm-icon-button-plain" href="<c:url value='/favoritegroup' />" aria-label="그룹 즐겨찾기로 돌아가기">
                <svg class="omm-icon" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#arrow-left" /></svg>
            </a>
            <p class="omm-header-title">그룹 즐겨찾기</p>
            <img class="omm-header-mark" src="<c:url value='/images/omm/rice-logo.svg' />" alt="">
        </header>
        <main id="main-content" class="omm-main omm-stack-lg">
            <div class="omm-page-heading">
                <h1>그룹 즐겨찾기 만들기</h1>
                <p>자주 함께 먹는 사람들을 모아 두세요.</p>
            </div>
            <c:set var="members" value="${sessionScope.favoriteGroup.members}" scope="request" />
            <c:url var="addMemberUrl" value="/favoritegroup/create/addmember" scope="request">
            </c:url>
            <c:url var="removeMemberUrl" value="/favoritegroup/create/removemember" scope="request">
            </c:url>
            <jsp:include page="favoritegroupmember.jsp" />
            <form method="post" action="<c:url value='/favoritegroup/create' />">
                <button class="omm-button omm-button-primary omm-button-wide" type="submit">그룹 만들기</button>
            </form>
        </main>
        <c:set var="ommCurrentPage" value="my" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
