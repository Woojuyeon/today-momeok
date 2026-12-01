<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>음식 검색</title>
</head>
<body>

    <h2>음식 조회 및 관리</h2>

    <a href="${pageContext.request.contextPath}/main">메인으로</a>

    <hr>

    <a href="${pageContext.request.contextPath}/food/createPage">
        <button type="button">음식 추가</button>
    </a>

    <hr>

    <form action="${pageContext.request.contextPath}/food/search" method="GET">

        <label for="foodName">음식 이름:</label>
        <input type="text" id="foodName" name="foodName"
               value="${param.foodName}" placeholder="음식 이름 검색">

        <label for="foodCategory">카테고리:</label>
        <select id="foodCategory" name="foodCategory">
            <option value="">전체</option>
            <option value="ASN" ${param.foodCategory == 'ASN' ? 'selected' : ''}>아시아</option>
            <option value="CHN" ${param.foodCategory == 'CHN' ? 'selected' : ''}>중식</option>
            <option value="ETC" ${param.foodCategory == 'ETC' ? 'selected' : ''}>기타</option>
            <option value="JPN" ${param.foodCategory == 'JPN' ? 'selected' : ''}>일식</option>
            <option value="KOR" ${param.foodCategory == 'KOR' ? 'selected' : ''}>한식</option>
            <option value="WES" ${param.foodCategory == 'WES' ? 'selected' : ''}>양식</option>
        </select>

        <button type="submit">검색</button>
    </form>

    <hr>

    <c:choose>
        <c:when test="${not empty requestScope.errorMessage}">
            <p role="alert"><c:out value="${requestScope.errorMessage}" /></p>
        </c:when>
        <c:otherwise>
            <jsp:include page="foodlist.jsp" />
        </c:otherwise>
    </c:choose>

</body>
</html>
