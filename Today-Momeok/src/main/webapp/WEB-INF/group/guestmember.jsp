<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko"><head><meta charset="UTF-8"><title>게스트 초대</title></head><body><main>
<h1><c:if test="${not empty hostName}"><c:out value="${hostName}" />(</c:if><c:out value="${hostId}" /><c:if test="${not empty hostName}">)</c:if>님과 함께 뭘 먹을지 결정해요!</h1>
<c:url var="likeUrl" value="/group/guestmember/like"><c:param name="token" value="${token}" /></c:url>
<c:url var="hateUrl" value="/group/guestmember/hate"><c:param name="token" value="${token}" /></c:url>
<a href="<c:out value='${likeUrl}' />">좋아하는 음식 (${likeCount})</a>
<a href="<c:out value='${hateUrl}' />">싫어하는 음식 (${hateCount})</a>
<c:if test="${not empty errorMessage}"><p role="alert"><c:out value="${errorMessage}" /></p></c:if>
<form method="post" action="<c:url value='/group/guestmember/' />">
    <input type="hidden" name="token" value="<c:out value='${token}' />">
    <label for="name">이름</label><input id="name" name="name" maxlength="20" value="<c:out value='${param.name}' />" required>
    <button type="submit">저장하기</button>
</form></main></body></html>
