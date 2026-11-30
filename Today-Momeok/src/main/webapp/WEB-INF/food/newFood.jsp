<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>음식 추가</title>
</head>
<body>

    <h2>새 음식 등록</h2>

    <a href="${pageContext.request.contextPath}/food/createPage">새로고침</a>
    <a href="${pageContext.request.contextPath}/main">메인으로</a>

    <hr>

    <!-- 오류 메시지 -->
    <c:if test="${not empty errorMessage}">
        <p style="color:red;">${errorMessage}</p>
    </c:if>

    <c:if test="${not empty duplicateMessage}">
        <p style="color:red;">${duplicateMessage}</p>
    </c:if>

    <!-- 음식 등록 -->
    <form action="${pageContext.request.contextPath}/food/create"
          method="POST">

        <label for="foodName">음식 이름:</label>
        <input type="text" id="foodName" name="foodName"
               value="${food.foodName}" required>
        <br><br>

        <label for="foodCategory">카테고리:</label>
        <select id="foodCategory" name="foodCategory" required>
            <option value="">카테고리 선택</option>
            <option value="ASN" ${food.foodCategory == 'ASN' ? 'selected' : ''}>아시아</option>
            <option value="CHN" ${food.foodCategory == 'CHN' ? 'selected' : ''}>중식</option>
            <option value="ETC" ${food.foodCategory == 'ETC' ? 'selected' : ''}>기타</option>
            <option value="JPN" ${food.foodCategory == 'JPN' ? 'selected' : ''}>일식</option>
            <option value="KOR" ${food.foodCategory == 'KOR' ? 'selected' : ''}>한식</option>
            <option value="WES" ${food.foodCategory == 'WES' ? 'selected' : ''}>양식</option>
        </select>
        <br><br>

        <label for="foodCalorie">칼로리:</label>
        <input type="number" id="foodCalorie" name="foodCalorie"
               value="${food.foodCalories}" min="0" required>
        <br><br>

        <button type="submit">등록</button>
    </form>

    <hr>

    <a href="${pageContext.request.contextPath}/food/search">음식 목록으로</a>

</body>
</html>