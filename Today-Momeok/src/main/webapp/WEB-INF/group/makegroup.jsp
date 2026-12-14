<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 함께 먹기</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <header class="omm-header omm-header-centered">
            <a class="omm-icon-button omm-icon-button-plain" href="<c:url value='/main' />" aria-label="홈으로 돌아가기">
                <svg class="omm-icon" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#arrow-left" /></svg>
            </a>
            <p class="omm-header-title">함께 먹기</p>
            <img class="omm-header-mark" src="<c:url value='/images/omm/rice-logo.svg' />" alt="">
        </header>

        <main id="main-content" class="omm-main omm-stack-lg">
            <ol class="omm-steps" aria-label="추천 진행 단계">
                <li class="is-active" aria-current="step"><span>1</span>멤버 선택</li>
                <li><span>2</span>메뉴 추천</li>
            </ol>

            <div class="omm-page-heading">
                <h1>누구와 함께 먹나요?</h1>
                <p>혼자도 좋고, 함께라면 더 좋아요.</p>
            </div>

            <section class="omm-card omm-card-padded omm-stack" aria-labelledby="members-heading">
                <div class="omm-section-heading">
                    <h2 id="members-heading" class="omm-section-title">같이 먹을 사람</h2>
                    <span class="omm-badge">멤버 선택</span>
                </div>
                <ul class="omm-members">
                    <c:forEach var="member" items="${group.members}" varStatus="memberStatus">
                        <li class="omm-member">
                            <c:set var="ommAvatarUserId" value="${member.userId}" />
                            <c:set var="ommAvatarClass" value="omm-avatar-${memberStatus.index mod 3}" />
                            <%@ include file="/WEB-INF/common/avatar.jspf" %>
                            <span class="omm-member-name">
                                <strong><c:out value="${empty member.userName ? member.userId : member.userName}" /></strong>
                                <c:if test="${member.userId eq sessionScope.userId}"><span class="omm-badge omm-badge-solid">나</span></c:if>
                            </span>
                            <small class="omm-member-id"><c:out value="${member.userId}" /></small>
                            <c:if test="${member.userId ne sessionScope.userId}">
                                <form method="post" action="<c:url value='/group/deletemember' />">
                                    <input type="hidden" name="userId" value="<c:out value='${member.userId}' />">
                                    <button class="omm-button omm-button-small omm-button-danger" type="submit"
                                            aria-label="<c:out value='${empty member.userName ? member.userId : member.userName}' /> 멤버 삭제">삭제</button>
                                </form>
                            </c:if>
                        </li>
                    </c:forEach>
                    <c:forEach var="guest" items="${group.guestMembers}">
                        <li class="omm-member">
                            <span class="omm-avatar" aria-hidden="true">
                                <svg class="omm-icon"><use href="<c:url value='/images/omm/icons.svg' />#user" /></svg>
                            </span>
                            <span class="omm-member-name"><strong><c:out value="${guest.name}" /></strong></span>
                            <span class="omm-badge">게스트</span>
                        </li>
                    </c:forEach>
                </ul>
                <c:if test="${empty group.members}"><p class="omm-muted">함께 먹을 사람을 추가해 주세요.</p></c:if>

                <form class="omm-stack" method="post" action="<c:url value='/group/addmember' />">
                    <label class="omm-label" for="userId">친구 아이디</label>
                    <div class="omm-input-row">
                        <input class="omm-input" type="text" id="userId" name="userId" placeholder="친구 아이디 입력" required maxlength="10">
                        <button class="omm-button omm-button-primary" type="submit">추가</button>
                    </div>
                </form>
                <c:if test="${not empty errorMessage}"><p class="omm-alert" role="alert"><c:out value="${errorMessage}" /></p></c:if>

                <a class="omm-button omm-button-outline omm-button-wide" href="<c:url value='/group/guestmember/link' />">
                    <svg class="omm-icon omm-icon-small" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#link" /></svg>
                    초대 링크 만들기
                </a>
                <form method="get" action="<c:url value='/group/favoritegrouplist' />">
                    <button class="omm-button omm-button-outline omm-button-wide" type="submit">그룹 즐겨찾기</button>
                </form>
            </section>

            <form class="omm-stack-lg" method="post" action="<c:url value='/group/makegroup' />">
                <section class="omm-stack" aria-labelledby="settings-heading">
                    <h2 id="settings-heading" class="omm-section-title">추천 설정</h2>
                    <div class="omm-card omm-card-padded omm-stack">
                        <label class="omm-switch-row" for="filterFoodLog">
                            <span><strong>최근 먹은 음식 제외</strong><small>색다른 메뉴를 만나볼까요?</small></span>
                            <span class="omm-switch">
                                <input id="filterFoodLog" type="checkbox" name="filterFoodLog" value="true" <c:if test="${group.filterFoodLog}">checked</c:if>>
                                <span class="omm-switch-track" aria-hidden="true"></span>
                            </span>
                        </label>
                        <div class="omm-period-row">
                            <label class="omm-label" for="filterDays">제외 기간</label>
                            <span class="omm-period-input"><span>최근</span><input class="omm-input" type="number" id="filterDays" name="filterDays" value="${group.filterDays}" min="0" max="31"><span>일</span></span>
                        </div>
                    </div>
                </section>
                <button class="omm-button omm-button-primary omm-button-wide" type="submit">함께 메뉴 추천받기</button>
            </form>
        </main>
        <c:set var="ommCurrentPage" value="group" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
