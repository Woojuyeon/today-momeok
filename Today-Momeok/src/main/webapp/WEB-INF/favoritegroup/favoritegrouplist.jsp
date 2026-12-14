<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:if test="${deleteFavoriteGroupFailed}">
    <p role="alert"><c:out value="${errorMessage}" /></p>
</c:if>
<form id="deleteFavorites" method="post" action="<c:url value='/favoritegroup/delete' />">
    <c:forEach var="id" items="${pendingGroupIds}">
        <input type="hidden" name="groupId" value="${id}">
    </c:forEach>
</form>
<c:if test="${not empty pendingGroupIds}">
    <p>삭제 예정 ${pendingGroupIds.size()}개 · 저장하기를 눌러야 삭제됩니다.</p>
</c:if>
<c:choose>
    <c:when test="${not empty lookupError}">
        <p role="alert"><c:out value="${lookupError}" /></p>
        <a href="<c:url value='/favoritegroup' />">다시 조회하기</a>
    </c:when>
    <c:when test="${empty favoriteGroupList and empty pendingGroupIds}">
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
        <button type="submit" form="deleteFavorites" name="groupId" value="${group.groupId}">삭제</button>
    </div>
</c:forEach>
