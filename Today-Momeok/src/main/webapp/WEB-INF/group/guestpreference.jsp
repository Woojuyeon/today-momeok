<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="ko"><head><meta charset="UTF-8"><title><c:out value="${title}" /></title></head><body>
<c:url var="backUrl" value="/group/guestmember/"><c:param name="token" value="${token}" /></c:url>
<c:url var="addUrl" value="/group/guestmember/${kind}/add"><c:param name="token" value="${token}" /></c:url>
<c:url var="searchUrl" value="/group/guestmember/${kind}" />
<c:url var="deleteUrl" value="/group/guestmember/${kind}/delete" />
<a href="<c:out value='${backUrl}' />">돌아가기</a><h1><c:out value="${title}" /></h1>
<a href="<c:out value='${addUrl}' />">음식 추가</a>
<form action="<c:out value='${searchUrl}' />" method="get">
    <input type="hidden" name="token" value="<c:out value='${token}' />">
    <label for="foodName">검색</label><input type="text" id="foodName" name="foodName" value="<c:out value='${param.foodName}' />">
    <label for="foodCategory">카테고리</label><select id="foodCategory" name="foodCategory">
        <option value="">전체</option><option value="ASN" ${param.foodCategory eq 'ASN' ? 'selected' : ''}>아시아</option>
        <option value="CHN" ${param.foodCategory eq 'CHN' ? 'selected' : ''}>중식</option>
        <option value="ETC" ${param.foodCategory eq 'ETC' ? 'selected' : ''}>기타</option>
        <option value="JPN" ${param.foodCategory eq 'JPN' ? 'selected' : ''}>일식</option>
        <option value="KOR" ${param.foodCategory eq 'KOR' ? 'selected' : ''}>한식</option>
        <option value="WES" ${param.foodCategory eq 'WES' ? 'selected' : ''}>양식</option>
    </select><button type="submit">검색</button>
</form>
<c:if test="${not empty errorMessage}"><p role="alert"><c:out value="${errorMessage}" /></p></c:if>
<c:choose><c:when test="${empty foods}"><p>표시할 음식이 없습니다.</p></c:when><c:otherwise><ul>
<c:forEach var="food" items="${foods}"><li><form action="<c:out value='${deleteUrl}' />" method="post">
<input type="hidden" name="token" value="<c:out value='${token}' />"><input type="hidden" name="foodId" value="${food.foodId}">
<c:out value="${food.foodName}" /><button type="submit" aria-label="<c:out value='${food.foodName}' /> 삭제">×</button>
</form></li></c:forEach></ul></c:otherwise></c:choose></body></html>
