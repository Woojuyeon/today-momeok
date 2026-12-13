<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="ko"><head><meta charset="UTF-8"><title>게스트 초대</title></head><body><main>
<h1><c:if test="${not empty hostName}"><c:out value="${hostName}" />(</c:if><c:out value="${hostId}" /><c:if test="${not empty hostName}">)</c:if>님에게 결과가 전송되었어요!</h1></main></body></html>
