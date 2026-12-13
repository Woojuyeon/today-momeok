<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<p>같이 먹을 사람</p>
<form method="post" action="${requestScope.removeMemberUrl}">
    <ul>
        <c:forEach var="member" items="${requestScope.members}">
            <li>
                이름: <c:out value="${member.userName}" />
                아이디: <c:out value="${member.userId}" />
                <c:if test="${member.userId ne sessionScope.userId}">
                    <button type="submit" name="userId" value="<c:out value='${member.userId}' />">삭제</button>
                </c:if>
            </li>
        </c:forEach>
    </ul>
</form>
