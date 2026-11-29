
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>싫어하는 음식 추가</title>
</head>
<body>

    <h1>싫어하는 음식 추가</h1>

    <button type="button"
        onclick="location.href='${pageContext.request.contextPath}/hate'">
        뒤로가기
    </button>

    <br>

    <form action="${pageContext.request.contextPath}/hate/add" method="get">

        <label for="foodName">음식 이름</label>
        <input type="text" id="foodName" name="foodName"
               placeholder="음식 이름 입력">

        <label for="foodCategory">카테고리</label>
        <select id="foodCategory" name="foodCategory">
            <option value="">전체</option>
            <option value="ASN">아시아</option>
            <option value="CHN">중식</option>
            <option value="ETC">기타</option>
            <option value="JPN">일식</option>
            <option value="KOR">한식</option>
            <option value="WES">양식</option>
        </select>

        <button type="submit">검색</button>
    </form>

    <br>

    <h2>검색 결과</h2>

    <div>
        <p>검색한 음식이 여기에 표시됩니다.</p>
    </div>

</body>
</html>
