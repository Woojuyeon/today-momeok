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
                    <button type="submit" ${empty requestScope.removeMemberUrl ? 'disabled' : ''}
                            name="userId" value="<c:out value='${member.userId}' />">삭제</button>
                </c:if>
            </li>
        </c:forEach>
    </ul>
</form>

<form method="post" action="${requestScope.addMemberUrl}">
    <label for="searchId">회원 아이디</label>
    <input type="search" id="searchId" placeholder="아이디 일부 입력 가능" name="searchId" value="<c:out value='${searchId}' />" required>
    <button type="submit">검색</button>
</form>

<c:if test="${not empty errorMessage}">
    <p role="alert"><c:out value="${errorMessage}" /></p>
</c:if>

<c:if test="${not empty searchResults}">
    <form method="post" action="${requestScope.addMemberUrl}">
        <input type="hidden" name="searchId" value="<c:out value='${searchId}' />">
        <table>
            <caption>회원 검색 결과</caption>
            <thead>
                <tr><th>아이디</th><th>이름</th><th>그룹 추가</th></tr>
            </thead>
            <tbody>
                <c:forEach var="user" items="${searchResults}">
                    <tr>
                        <td><c:out value="${user.userId}" /></td>
                        <td><c:out value="${user.userName}" /></td>
                        <td><button type="submit" name="userId" value="<c:out value='${user.userId}' />">추가</button></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </form>
</c:if>
