
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>음식 정보 수정</title>
</head>
<body>

    <h1>음식 정보 수정</h1>

    <button type="button"
        onclick="location.href='${pageContext.request.contextPath}/food/search'">
        돌아가기
    </button>

    <hr>

    <c:if test="${not empty errorMessage}">
        <p role="alert"><c:out value="${errorMessage}"/></p>
    </c:if>

    <c:if test="${not empty food}">
    <form action="${pageContext.request.contextPath}/food/update" method="POST" enctype="multipart/form-data">

        <input type="hidden" name="foodId" value="${food.foodId}">

        <p>
            <label for="foodName">음식 이름:</label>
            <input type="text" id="foodName" name="foodName"
                   value="<c:out value='${food.foodName}'/>" required>
        </p>

        <p>
            <label for="foodCategory">카테고리:</label>
            <select id="foodCategory" name="foodCategory" required>
                <option value="ASN" ${food.foodCategory eq 'ASN' ? 'selected' : ''}>아시아</option>
                <option value="CHN" ${food.foodCategory eq 'CHN' ? 'selected' : ''}>중식</option>
                <option value="ETC" ${food.foodCategory eq 'ETC' ? 'selected' : ''}>기타</option>
                <option value="JPN" ${food.foodCategory eq 'JPN' ? 'selected' : ''}>일식</option>
                <option value="KOR" ${food.foodCategory eq 'KOR' ? 'selected' : ''}>한식</option>
                <option value="WES" ${food.foodCategory eq 'WES' ? 'selected' : ''}>양식</option>
            </select>
        </p>

        <p>
            <label for="foodCalorie">음식 칼로리:</label>
            <input type="number" id="foodCalorie" name="foodCalorie"
                   value="${food.foodCalories}" min="0" required>
            kcal
        </p>

        <p>
            <label for="image">새 음식 사진 (선택, JPEG·PNG·GIF·BMP, 최대 5 MB)</label>
            <input type="file" id="image" name="image" accept="image/jpeg,image/png,image/gif,image/bmp"
                   aria-describedby="imageHint">
            <small id="imageHint">사진을 선택하지 않으면 기존 사진을 유지합니다.</small>
        </p>

        <button type="submit">음식 수정</button>

    </form>
    </c:if>

</body>
</html>
