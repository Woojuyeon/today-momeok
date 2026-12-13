<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
    <h2>오늘의 추천 음식</h2>
    <c:choose>
        <c:when test="${not empty food}">
            <c:if test="${not empty todayFoodImage}">
                <img src="data:image/${todayFoodImageType};base64,${todayFoodImage}" alt="<c:out value='${food.foodName}' />">
            </c:if>
            <p><c:out value="${food.foodName}" /></p>
            <p>카테고리 : <c:choose>
                <c:when test="${food.foodCategory eq 'KOR'}">한식</c:when>
                <c:when test="${food.foodCategory eq 'JPN'}">일식</c:when>
                <c:when test="${food.foodCategory eq 'CHN'}">중식</c:when>
                <c:when test="${food.foodCategory eq 'WES'}">양식</c:when>
                <c:when test="${food.foodCategory eq 'ASN'}">아시안</c:when>
                <c:when test="${food.foodCategory eq 'ETC'}">기타</c:when>
                <c:otherwise><c:out value="${food.foodCategory}" /></c:otherwise>
            </c:choose></p>
            <p>칼로리 : <c:out value="${food.foodCalories}" /> kcal</p>
        </c:when>
        <c:otherwise>
            <p>추천할 음식이 없습니다.</p>
        </c:otherwise>
    </c:choose>
