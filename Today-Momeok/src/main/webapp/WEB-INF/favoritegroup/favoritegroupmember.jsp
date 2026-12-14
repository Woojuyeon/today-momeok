<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<section class="omm-card omm-card-padded omm-stack" aria-labelledby="members-heading">
    <div class="omm-section-heading">
        <h2 id="members-heading" class="omm-section-title">같이 먹을 사람</h2>
        <span class="omm-badge">멤버 선택</span>
    </div>
    <form method="post" action="${requestScope.removeMemberUrl}">
        <ul class="omm-members">
            <c:forEach var="memberOrder" begin="0" end="1">
                <c:forEach var="member" items="${requestScope.members}" varStatus="status">
                    <c:if test="${(memberOrder eq 0 and member.userId eq sessionScope.userId) or (memberOrder eq 1 and member.userId ne sessionScope.userId)}">
                        <li class="omm-member">
                            <c:set var="ommAvatarUserId" value="${member.userId}" />
                            <c:set var="ommAvatarClass" value="omm-avatar-${status.index mod 3}" />
                            <%@ include file="/WEB-INF/common/avatar.jspf" %>
                            <span class="omm-member-name">
                                <strong><c:out value="${empty member.userName ? member.userId : member.userName}" /></strong>
                                <c:if test="${member.userId eq sessionScope.userId}"><span class="omm-badge omm-badge-solid">나</span></c:if>
                            </span>
                            <small class="omm-member-id"><c:out value="${member.userId}" /></small>
                            <c:if test="${member.userId ne sessionScope.userId}">
                                <button class="omm-button omm-button-small omm-button-danger" type="submit" ${empty requestScope.removeMemberUrl ? 'disabled' : ''}
                                        name="userId" value="<c:out value='${member.userId}' />"
                                        aria-label="<c:out value='${member.userName}' /> 멤버 삭제">삭제</button>
                            </c:if>
                        </li>
                    </c:if>
                </c:forEach>
            </c:forEach>
        </ul>
    </form>
    <c:if test="${empty requestScope.members}"><p class="omm-muted">함께 먹을 사람을 추가해 주세요.</p></c:if>
</section>

<section class="omm-card omm-card-padded omm-stack" aria-labelledby="search-heading">
    <div class="omm-stack">
        <h2 id="search-heading" class="omm-section-title">멤버 추가하기</h2>
        <p class="omm-muted">회원 아이디로 함께 먹을 사람을 찾아보세요.</p>
    </div>
    <form class="omm-stack" method="post" action="${requestScope.addMemberUrl}">
        <label class="omm-label" for="searchId">회원 아이디</label>
        <div class="omm-input-row">
            <input class="omm-input" type="search" id="searchId" placeholder="아이디 일부로도 검색할 수 있어요" name="searchId" value="<c:out value='${searchId}' />" required>
            <button class="omm-button omm-button-primary" type="submit">검색</button>
        </div>
    </form>
    <c:if test="${not empty errorMessage}">
        <p class="omm-alert" role="alert"><c:out value="${errorMessage}" /></p>
    </c:if>
    <c:if test="${not empty searchResults}">
        <div class="omm-section-heading">
            <h3 class="omm-section-title">회원 검색 결과</h3>
            <span class="omm-badge">${searchResults.size()}명</span>
        </div>
        <form method="post" action="${requestScope.addMemberUrl}">
            <input type="hidden" name="searchId" value="<c:out value='${searchId}' />">
            <ul class="omm-members">
                <c:forEach var="user" items="${searchResults}" varStatus="status">
                    <li class="omm-member">
                        <c:set var="ommAvatarUserId" value="${user.userId}" />
                        <c:set var="ommAvatarClass" value="omm-avatar-${status.index mod 3}" />
                        <%@ include file="/WEB-INF/common/avatar.jspf" %>
                        <span class="omm-member-name"><strong><c:out value="${empty user.userName ? user.userId : user.userName}" /></strong></span>
                        <small class="omm-member-id"><c:out value="${user.userId}" /></small>
                        <button class="omm-button omm-button-small omm-button-outline" type="submit" name="userId" value="<c:out value='${user.userId}' />"
                                aria-label="<c:out value='${user.userName}' /> 멤버 추가">추가</button>
                    </li>
                </c:forEach>
            </ul>
        </form>
    </c:if>
</section>
