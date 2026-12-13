<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<p>같이 먹을 사람</p>
<ul>
    <c:forEach var="member" items="${requestScope.members}">
        <li>
            이름: <c:out value="${member.userName}" />
            아이디: <c:out value="${member.userId}" />
        </li>
    </c:forEach>
</ul>
