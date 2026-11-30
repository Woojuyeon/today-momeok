<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>싫어하는 음식</title>
</head>
<body>

    <h1>싫어하는 음식</h1>
	
	<div>
	<button type="button"
        onclick="location.href='${pageContext.request.contextPath}/user/menu'">
        뒤로가기
    </button>
    
 	<button type="button"
        onclick="location.href='${pageContext.request.contextPath}/hate/add'">
        싫어하는 음식 추가
    </button>
    </div>
    

    <br>

   

   <br>

    <form action="${pageContext.request.contextPath}/like" method="get">

        <label for="foodName">음식 이름 검색</label>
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

    <h2>싫어하는 음식 목록</h2>

    <div>
        <p>등록된 싫어하는 음식이 여기에 표시됩니다.</p>
    </div>

</body>
</html>
