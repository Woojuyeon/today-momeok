<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:if test="${empty favoriteGroupList}">
    <p>즐겨찾기한 그룹이 없습니다.</p>
</c:if>
<c:forEach var="group" items="${favoriteGroupList}">
    <div>
        <c:forEach var="member" items="${group.members}" varStatus="status">
            <c:if test="${not status.first}">, </c:if><c:out value="${member.userName}" />
        </c:forEach>
        <form method="get" action="<c:url value='/favoritegroup/edit' />">
            <button type="submit" name="groupId" value="${group.groupId}">수정</button>
        </form>
        <button type="button" disabled>삭제</button>
    </div>
</c:forEach>
