<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 즐겨찾는 그룹 추가</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="즐겨찾는 그룹 추가" />
        <c:set var="ommBackPath" value="/favoritegroup" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
            <div class="omm-page-heading">
                <h1>함께 먹을 그룹 만들기</h1>
                <p>친구 이름을 검색하고 자주 만나는 그룹을 저장해 보세요.</p>
            </div>
            <section class="omm-card omm-card-padded omm-stack" aria-labelledby="favorite-members-heading">
                <h2 id="favorite-members-heading" class="omm-section-title">같이 먹을 사람</h2>
                <c:set var="members" value="${sessionScope.favoriteGroup.members}" scope="request" />
                <c:url var="removeMemberUrl" value="/favoritegroup/create/removemember" scope="request" />
                <jsp:include page="favoritegroupmember.jsp" />
            </section>
            <c:url var="addMemberUrl" value="/favoritegroup/create/addmember" />
            <form class="omm-stack" method="post" action="${addMemberUrl}">
                <label class="omm-label" for="userName">회원 이름</label>
                <div class="omm-input-row">
                    <input class="omm-input" type="search" id="userName" name="userName" value="<c:out value='${searchName}' />" placeholder="친구 이름 입력" required>
                    <button class="omm-button omm-button-primary" type="submit">검색</button>
                </div>
            </form>
            <c:if test="${not empty errorMessage}">
                <p class="omm-alert" role="alert"><c:out value="${errorMessage}" /></p>
            </c:if>
            <c:if test="${not empty searchResults}">
                <section class="omm-stack" aria-labelledby="member-search-heading">
                    <h2 id="member-search-heading" class="omm-section-title">회원 검색 결과</h2>
                    <form class="omm-stack" method="post" action="${addMemberUrl}">
                        <input type="hidden" name="userName" value="<c:out value='${searchName}' />">
                        <c:forEach var="user" items="${searchResults}">
                            <div class="omm-card omm-card-padded omm-stack">
                                <strong><c:out value="${user.userName}" /></strong>
                                <span class="omm-muted"><c:out value="${user.userId}" /></span>
                                <button class="omm-button omm-button-outline omm-button-small" type="submit" name="userId" value="<c:out value='${user.userId}' />">그룹에 추가</button>
                            </div>
                        </c:forEach>
                    </form>
                </section>
            </c:if>
            <form method="post" action="<c:url value='/favoritegroup/create' />">
                <button class="omm-button omm-button-primary omm-button-wide" type="submit">그룹 만들기</button>
            </form>
        </main>
        <c:set var="ommCurrentPage" value="my" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
