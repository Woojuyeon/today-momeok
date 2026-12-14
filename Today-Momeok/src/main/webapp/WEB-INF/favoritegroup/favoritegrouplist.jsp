<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:if test="${deleteFavoriteGroupFailed}">
    <p role="alert"><c:out value="${errorMessage}" /></p>
</c:if>
<c:choose>
    <c:when test="${not empty lookupError}">
        <p role="alert"><c:out value="${lookupError}" /></p>
        <a href="<c:url value='/favoritegroup' />">다시 조회하기</a>
    </c:when>
    <c:when test="${empty favoriteGroupList}">
        <p>즐겨찾기한 그룹이 없습니다.</p>
    </c:when>
</c:choose>
<c:forEach var="group" items="${favoriteGroupList}">
    <div>
        <c:forEach var="member" items="${group.members}" varStatus="status">
            <c:if test="${not status.first}">, </c:if><c:out value="${member.userName}" />
        </c:forEach>
        <form method="get" action="<c:url value='/favoritegroup/edit' />">
            <button type="submit" name="groupId" value="${group.groupId}">수정</button>
        </form>
        <button type="button" popovertarget="delete-${group.groupId}">삭제</button>
        <div id="delete-${group.groupId}" popover role="dialog" aria-labelledby="question-${group.groupId}">
            <p id="question-${group.groupId}">정말로 삭제하시겠습니까?</p>
            <form method="post" action="<c:url value='/favoritegroup/delete' />">
                <input type="hidden" name="groupId" value="${group.groupId}">
                <button type="submit" name="action" value="confirm">예</button>
                <button type="button" popovertarget="delete-${group.groupId}" popovertargetaction="hide" autofocus>아니오</button>
            </form>
        </div>
    </div>
</c:forEach>
