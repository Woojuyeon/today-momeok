
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %> 
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>음식 상세 정보</title>
</head>
<body>

    <h1>음식 상세 정보</h1>

    <hr>

    <table border="1">
        <c:if test="${not empty foodImageSrc}">
            <tr>
                <th>음식 사진</th>
                <td><img src="${foodImageSrc}" alt="음식 사진" style="max-width: 320px; max-height: 320px;"></td>
            </tr>
        </c:if>
        <tr>
            <th>음식 이름</th>
            <td>${food.foodName}</td>
        </tr>

        <tr>
            <th>카테고리</th>
            <td>
            	<c:choose> 
    			<c:when test="${food.foodCategory eq 'KOR'}">한식</c:when>
    			<c:when test="${food.foodCategory eq 'JPN'}">일식</c:when>
    			<c:when test="${food.foodCategory eq 'CHN'}">중식</c:when>
    			<c:when test="${food.foodCategory eq 'WST'}">양식</c:when>
    			<c:when test="${food.foodCategory eq 'ASN'}">아시안</c:when>
    			<c:when test="${food.foodCategory eq 'ETC'}">기타</c:when>
    			<c:otherwise>${food.foodCategory}</c:otherwise>
				</c:choose>
            
            </td>
        </tr>

        <tr>
            <th>칼로리</th>
            <td>${food.foodCalories} kcal</td>
        </tr>
    </table>

    <hr>

    <form action="<c:url value="${closePath}"/>" method="get">
        <c:if test="${closePath eq '/like' or closePath eq '/hate'}">
            <input type="hidden" name="foodName" value="<c:out value="${param.foodName}"/>">
            <input type="hidden" name="foodCategory" value="<c:out value="${param.foodCategory}"/>">
        </c:if>
        <button type="submit">닫기</button>
    </form>

</body>
</html>
