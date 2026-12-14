<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:if test="${deleteFavoriteGroupFailed}">
    <p class="omm-alert" role="alert"><c:out value="${errorMessage}" /></p>
</c:if>
<c:choose>
    <c:when test="${not empty lookupError}">
        <p class="omm-alert" role="alert"><c:out value="${lookupError}" /></p>
        <a href="<c:url value='/favoritegroup' />">다시 조회하기</a>
    </c:when>
    <c:when test="${empty favoriteGroupList}">
        <p>즐겨찾기한 그룹이 없습니다.</p>
    </c:when>
</c:choose>
<c:forEach var="group" items="${favoriteGroupList}">
    <div class="omm-card omm-card-padded omm-stack">
        <ul class="omm-members">
            <c:forEach var="memberOrder" begin="0" end="1">
                <c:forEach var="member" items="${group.members}" varStatus="status">
                    <c:if test="${(memberOrder eq 0 and member.userId eq sessionScope.userId) or (memberOrder eq 1 and member.userId ne sessionScope.userId)}">
                        <li class="omm-member">
                            <c:set var="ommAvatarUserId" value="${member.userId}" />
                            <c:set var="ommAvatarClass" value="omm-avatar-${status.index mod 3}" />
                            <%@ include file="/WEB-INF/common/avatar.jspf" %>
                            <span class="omm-member-name"><strong><c:out value="${empty member.userName ? member.userId : member.userName}" /></strong></span>
                            <small class="omm-member-id"><c:out value="${member.userId}" /></small>
                        </li>
                    </c:if>
                </c:forEach>
            </c:forEach>
        </ul>
        <form class="omm-stack" method="get" action="<c:url value='/favoritegroup/edit' />">
            <button class="omm-button omm-button-outline" type="submit" name="groupId" value="${group.groupId}">수정</button>
        </form>
        <button class="omm-button omm-button-danger" type="button" popovertarget="delete-${group.groupId}">삭제</button>
        <div class="omm-favorite-confirm" id="delete-${group.groupId}" popover role="dialog" aria-labelledby="question-${group.groupId}" aria-describedby="delete-description-${group.groupId}">
            <h2 class="omm-section-title" id="question-${group.groupId}">그룹 즐겨찾기를 삭제할까요?</h2>
            <p class="omm-muted" id="delete-description-${group.groupId}">즐겨찾기 목록에서 이 그룹이 사라져요.</p>
            <form class="omm-favorite-confirm-actions" method="post" action="<c:url value='/favoritegroup/delete' />">
                <input class="omm-input" type="hidden" name="groupId" value="${group.groupId}">
                <button class="omm-button omm-button-danger" type="submit" name="action" value="confirm">삭제하기</button>
                <button class="omm-button omm-button-outline" type="button" popovertarget="delete-${group.groupId}" popovertargetaction="hide" autofocus>취소</button>
            </form>
        </div>
    </div>
</c:forEach>
