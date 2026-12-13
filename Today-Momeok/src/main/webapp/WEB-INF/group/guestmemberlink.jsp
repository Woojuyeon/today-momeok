<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="ko"><head><meta charset="UTF-8"><title>게스트 초대</title></head><body><main>
<a href="<c:url value='/group' />">돌아가기</a><h1>링크를 생성했습니다!</h1>
<label for="inviteUrl">초대 링크</label><input id="inviteUrl" type="text" readonly value="<c:out value='${inviteUrl}' />">
<button type="button" onclick="navigator.clipboard.writeText(document.getElementById('inviteUrl').value)">링크 복사하기</button>
</main></body></html>