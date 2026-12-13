<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head><meta charset="UTF-8"><title>음식 추천 결과</title></head>
<body>
<main>
    <h1>음식 추천 결과</h1>
    <a href="<c:url value='/group' />">돌아가기</a>
    <c:choose>
        <c:when test="${not empty food}">
            <form method="post" action="<c:url value='/recommend/result' />">
                <input type="hidden" name="index" value="${nextIndex}">
                <button type="submit" <c:if test="${not hasOtherFood}">disabled</c:if>>다른 음식</button>
            </form>
            <c:if test="${not empty foodImage}"><img src="data:image/${foodImageType};base64,${foodImage}" alt="<c:out value='${food.foodName}' />"></c:if>
            <h2><c:out value="${food.foodName}" /></h2>
            <p><c:choose>
                <c:when test="${food.foodCategory eq 'KOR'}">한식</c:when>
                <c:when test="${food.foodCategory eq 'JPN'}">일식</c:when>
                <c:when test="${food.foodCategory eq 'CHN'}">중식</c:when>
                <c:when test="${food.foodCategory eq 'WES'}">양식</c:when>
                <c:when test="${food.foodCategory eq 'ASN'}">아시안</c:when>
                <c:when test="${food.foodCategory eq 'ETC'}">기타</c:when>
                <c:otherwise><c:out value="${food.foodCategory}" /></c:otherwise>
            </c:choose></p>
            <form method="post" action="<c:url value='/user/foodlog' />">
            	<input type="hidden" name="foodId" value="${food.foodId}">
    			
            	<button type="submit">맛있게 잘 먹었습니다!</button>
            </form>
        </c:when>
        <c:otherwise><p>조건에 맞는 추천 음식이 없습니다.</p></c:otherwise>
    </c:choose>
</main>
</body>
</html>
