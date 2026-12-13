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
        <a href="<c:url value='/user/menu' />">사용자 메뉴로 돌아가기</a>
        <h1>간편 선호도</h1>
        <p>이 음식, 좋아하세요? 선택하면 바로 저장돼요.</p>
        <nav aria-label="내 음식 취향">
            <a href="<c:url value='/preference/like' />">좋아하는 음식 보기</a>
            <a href="<c:url value='/preference/hate' />">싫어하는 음식 보기</a>
        </nav>
    </header>

    <main>
        <c:if test="${not empty noticeMessage}">
            <p role="status"><c:out value="${noticeMessage}" /></p>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <p role="alert"><c:out value="${errorMessage}" /></p>
        </c:if>

        <c:choose>
            <c:when test="${loadFailed}">
                <a href="<c:url value='/preference/quick' />">다시 불러오기</a>
            </c:when>
            <c:when test="${not empty food}">
                <article aria-labelledby="quick-food-name">
                    <h2 id="quick-food-name"><c:out value="${food.foodName}" /></h2>
                    <c:choose>
                        <c:when test="${not empty foodImageSource}">
                            <img src="<c:out value='${foodImageSource}' />" alt="<c:out value='${food.foodName}' />" width="240">
                        </c:when>
                        <c:otherwise><p>등록된 음식 사진이 없어요.</p></c:otherwise>
                    </c:choose>
                    <p><c:out value="${categoryName}" /> · <c:out value="${food.foodCalories}" /> kcal</p>
                    <form method="post" action="<c:url value='/preference/quick' />">
                        <input type="hidden" name="token" value="<c:out value='${token}' />">
                        <input type="hidden" name="foodId" value="${food.foodId}">
                        <button type="submit" name="choice" value="hate">싫어요</button>
                        <button type="submit" name="choice" value="skip">건너뛰기</button>
                        <button type="submit" name="choice" value="like">좋아요</button>
                    </form>
                </article>
                <p>아직 선택하지 않은 음식 <c:out value="${remainingCount}" />개</p>
            </c:when>
            <c:when test="${skippedCount gt 0}">
                <h2>이번에 볼 음식을 모두 확인했어요.</h2>
                <p>건너뛴 음식 <c:out value="${skippedCount}" />개를 다시 선택할 수 있어요.</p>
            </c:when>
            <c:otherwise>
                <h2>지금 선택할 음식이 없어요.</h2>
                <p>모든 음식의 취향을 선택했거나, 아직 등록된 음식이 없어요.</p>
                <a href="<c:url value='/preference/quick' />">새 음식 확인하기</a>
            </c:otherwise>
        </c:choose>

        <c:if test="${not loadFailed and skippedCount gt 0}">
            <form method="post" action="<c:url value='/preference/quick' />">
                <input type="hidden" name="token" value="<c:out value='${token}' />">
                <button type="submit" name="choice" value="restart">건너뛴 음식 다시 보기</button>
            </form>
        </c:if>
    </main>
</body>
</html>
