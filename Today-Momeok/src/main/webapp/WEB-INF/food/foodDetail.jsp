
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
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
        <tr>
            <th>음식 이름</th>
            <td>${food.foodName}</td>
        </tr>

        <tr>
            <th>카테고리</th>
            <td>${food.foodCategory}</td>
        </tr>

        <tr>
            <th>칼로리</th>
            <td>${food.foodCalories} kcal</td>
        </tr>
    </table>

    <hr>

    <button type="button"
        onclick="location.href='${pageContext.request.contextPath}/food/search'">
        닫기
    </button>

</body>
</html>
