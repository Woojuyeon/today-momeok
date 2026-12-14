<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<form method="post" action="${requestScope.removeMemberUrl}">
    <ul class="omm-stack">
        <c:forEach var="member" items="${requestScope.members}">
            <li class="omm-stack">
                <div class="omm-member-name">
                    <strong><c:out value="${member.userName}" /></strong>
                    <c:if test="${member.userId eq sessionScope.userId}"><span class="omm-badge omm-badge-solid">나</span></c:if>
                </div>
                <span class="omm-help omm-text-center"><c:out value="${member.userId}" /></span>
                <c:if test="${member.userId ne sessionScope.userId}">
                    <button class="omm-button omm-button-small omm-button-danger" type="submit" name="userId" value="<c:out value='${member.userId}' />"
                            aria-label="<c:out value='${member.userName}' /> 멤버 삭제">삭제</button>
                </c:if>
            </li>
        </c:forEach>
    </ul>
</form>
