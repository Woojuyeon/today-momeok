<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>좋아하는 음식 추가</title>
</head>
<body>
    <a href="<c:url value="/like"/>">돌아가기</a>
    <h1>좋아하는 음식 추가</h1>

    <form action="<c:url value="/like/add"/>" method="get">
        <label for="foodName">검색</label>
        <input type="text" id="foodName" name="foodName" value="<c:out value="${param.foodName}"/>">

        <label for="foodCategory">카테고리</label>
        <select id="foodCategory" name="foodCategory">
            <option value="">전체</option>
            <option value="ASN" ${param.foodCategory eq 'ASN' ? 'selected' : ''}>아시아</option>
            <option value="CHN" ${param.foodCategory eq 'CHN' ? 'selected' : ''}>중식</option>
            <option value="ETC" ${param.foodCategory eq 'ETC' ? 'selected' : ''}>기타</option>
            <option value="JPN" ${param.foodCategory eq 'JPN' ? 'selected' : ''}>일식</option>
            <option value="KOR" ${param.foodCategory eq 'KOR' ? 'selected' : ''}>한식</option>
            <option value="WES" ${param.foodCategory eq 'WES' ? 'selected' : ''}>양식</option>
        </select>
        <button type="submit">검색</button>
    </form>

    <c:if test="${not empty errorMessage}">
        <p role="alert"><c:out value="${errorMessage}"/></p>
    </c:if>

    <c:choose>
        <c:when test="${empty foods}">
            <p>검색 결과가 없습니다.</p>
        </c:when>
        <c:otherwise>
            <form action="<c:url value="/preference/like/add"/>" method="post">
                <input type="hidden" name="foodName" value="<c:out value="${param.foodName}"/>">
                <input type="hidden" name="foodCategory" value="<c:out value="${param.foodCategory}"/>">
                <ul>
                    <c:forEach var="food" items="${foods}">
                        <li>
                            <label>
                                <input type="checkbox" name="foodId" value="${food.foodId}">
                                <c:out value="${food.foodName}"/>
                            </label>
                        </li>
                    </c:forEach>
                </ul>
                <button type="submit">선택한 음식 추가</button>
            </form>
        </c:otherwise>
    </c:choose>
</body>
</html>
