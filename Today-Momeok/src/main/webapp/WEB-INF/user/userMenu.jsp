<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>사용자 메뉴</title>
</head>
<body>

    <h1>사용자 메뉴</h1>

    <div>
        <button type="button" onclick="location.href='${pageContext.request.contextPath}/main'">
            돌아가기
        </button>

        <button type="button" onclick="location.href='${pageContext.request.contextPath}/user/view'">
            설정
        </button>
    </div>

<br>

    <div>
        <button type="button" onclick="location.href='${pageContext.request.contextPath}/like'">
            좋아하는 음식
        </button>

        <button type="button" onclick="location.href='${pageContext.request.contextPath}/hate'">
            싫어하는 음식
        </button>
        <button type="button" onclick="location.href='${pageContext.request.contextPath}/preference/quick?from=/user/menu'">
            간편 선호도
        </button>
    </div>

<br>

    <div>
        <button type="button" onclick="location.href='${pageContext.request.contextPath}/favoritegroup'">
            그룹 즐겨찾기
        </button>
    </div>

<br>

    <div>
        <button type="button" onclick="location.href='${pageContext.request.contextPath}/user/foodlog'">
            음식 기록
        </button>
    </div>

</body>
</html>
