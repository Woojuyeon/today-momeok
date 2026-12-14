<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 그룹 즐겨찾기</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="그룹 즐겨찾기" />
        <c:set var="ommBackPath" value="/group" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">

    <h1 class="omm-section-title">그룹 즐겨찾기</h1>


    <c:if test="${empty favoriteGroupList}">
        <p>즐겨찾기한 그룹이 없습니다.</p>
    </c:if>
    <c:forEach var="group" items="${favoriteGroupList}">
        <form class="omm-card omm-card-padded" method="post" action="<c:url value='/group/favoritegrouplist' />">
            <input type="hidden" name="groupId" value="<c:out value='${group.groupId}' />">
            <button class="omm-button omm-button-outline omm-button-wide" type="submit"><c:forEach var="member" items="${group.members}" varStatus="status"><c:if test="${not status.first}">, </c:if><c:out value="${member.userName}" /></c:forEach></button>
        </form>
    </c:forEach>

        </main>
        <c:set var="ommCurrentPage" value="home" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
