<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 그룹 즐겨찾기 편집</title>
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
                <h1>그룹 즐겨찾기 편집</h1>
                <p>함께 먹을 멤버를 바꾸고 저장해 주세요.</p>
            </div>
            <c:set var="members" value="${sessionScope.editingFavoriteGroup.members}" scope="request" />
            <c:url var="addMemberUrl" value="/favoritegroup/edit/addmember" scope="request">
                <c:param name="groupId" value="${sessionScope.editingFavoriteGroup.groupId}" />
            </c:url>
            <c:url var="removeMemberUrl" value="/favoritegroup/edit/removemember" scope="request">
                <c:param name="groupId" value="${sessionScope.editingFavoriteGroup.groupId}" />
            </c:url>
            <jsp:include page="favoritegroupmember.jsp" />
            <form method="post" action="<c:url value='/favoritegroup/edit' />">
                <input type="hidden" name="groupId" value="${sessionScope.editingFavoriteGroup.groupId}">
                <button class="omm-button omm-button-primary omm-button-wide" type="submit">변경사항 저장하기</button>
            </form>
        </main>
        <c:set var="ommCurrentPage" value="my" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
