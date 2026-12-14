<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>간편 선호도 | 오늘 뭐 먹지</title>
</head>
<body>
    <header>
        <a href="<c:url value='/user/menu' />">돌아가기</a>
        <h1>간편 선호도</h1>
        <p>이 음식, 좋아하세요? 선택하면 바로 저장돼요.</p>
    </header>
    <main>
        <c:if test="${not empty errorMessage}">
            <p role="alert"><c:out value="${errorMessage}" /></p>
        </c:if>
        <c:choose>
            <c:when test="${not empty food}">
                <article aria-labelledby="quick-food-name">
                    <h2 id="quick-food-name"><c:out value="${food.foodName}" /></h2>
                    <c:choose>
                        <c:when test="${not empty foodImageSource}">
                            <img src="<c:out value='${foodImageSource}' />" alt="<c:out value='${food.foodName}' />" width="240">
                        </c:when>
                        <c:otherwise><p>등록된 음식 사진이 없어요.</p></c:otherwise>
                    </c:choose>
                    <p><c:out value="${food.foodCalories}" /> kcal</p>
                    <form method="post" action="<c:url value='/preference/quick/like' />">
                        <input type="hidden" name="foodId" value="${food.foodId}">
                        <button type="submit">좋아요</button>
                    </form>
                    <form method="post" action="<c:url value='/preference/quick/hate' />">
                        <input type="hidden" name="foodId" value="${food.foodId}">
                        <button type="submit">싫어요</button>
                    </form>
                </article>
            </c:when>
            <c:when test="${empty errorMessage}">
                <p>새로 선택할 음식이 없어요.</p>
            </c:when>
        </c:choose>
        <a href="<c:url value='/preference/quick' />">건너뛰기 / 다른 음식 보기</a>
    </main>
</body>
</html>
