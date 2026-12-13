<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>간편 선호도 | 오늘 뭐 먹지</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
    <c:set var="ommPageTitle" value="간편 선호도" />
    <c:set var="ommBackPath" value="/preference/like" />
    <%@ include file="/WEB-INF/common/page-header.jspf" %>
    <main id="main-content" class="omm-main omm-stack-lg">
        <div class="omm-page-heading">
            <p class="omm-eyebrow">하나씩 골라 쌓는 내 취향</p>
            <h1>이 음식, 좋아하세요?</h1>
            <p>좋아요 또는 싫어요를 누르면 바로 저장돼요.<br>고민되는 음식은 건너뛰어도 괜찮아요.</p>
        </div>
        <nav class="omm-tabs" aria-label="내 음식 취향">
            <a href="<c:url value='/preference/like' />">좋아하는 음식 보기</a>
            <a href="<c:url value='/preference/hate' />">싫어하는 음식 보기</a>
        </nav>
        <c:if test="${not empty noticeMessage}">
            <p class="omm-alert omm-alert-success" role="status"><c:out value="${noticeMessage}" /></p>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <p class="omm-alert" role="alert"><c:out value="${errorMessage}" /></p>
        </c:if>

        <c:choose>
            <c:when test="${loadFailed}">
                <a class="omm-button omm-button-outline omm-button-wide" href="<c:url value='/preference/quick' />">다시 불러오기</a>
            </c:when>
            <c:when test="${not empty food}">
                <article class="omm-card omm-recommendation" aria-labelledby="quick-food-name">
                    <div class="omm-food-visual">
                    <c:choose>
                        <c:when test="${not empty foodImageSource}">
                            <img class="omm-food-image" src="<c:out value='${foodImageSource}' />" alt="<c:out value='${food.foodName}' />">
                        </c:when>
                        <c:otherwise><img class="omm-food-placeholder" src="<c:url value='/images/omm/rice-bowl.svg' />" alt="등록된 음식 사진이 없어 밥그릇 일러스트를 표시합니다."></c:otherwise>
                    </c:choose>
                    </div>
                    <div class="omm-food-content omm-stack">
                    <div class="omm-food-title-row">
                        <h2 id="quick-food-name"><c:out value="${food.foodName}" /></h2>
                        <span class="omm-badge"><c:out value="${categoryName}" /></span>
                    </div>
                    <p class="omm-food-calories"><c:out value="${food.foodCalories}" /> kcal</p>
                    <form class="omm-quick-actions" method="post" action="<c:url value='/preference/quick' />">
                        <input type="hidden" name="token" value="<c:out value='${token}' />">
                        <input type="hidden" name="foodId" value="${food.foodId}">
                        <button class="omm-button omm-button-danger" type="submit" name="choice" value="hate">싫어요</button>
                        <button class="omm-button omm-button-outline" type="submit" name="choice" value="skip">건너뛰기</button>
                        <button class="omm-button omm-button-primary" type="submit" name="choice" value="like">좋아요</button>
                    </form>
                    </div>
                </article>
                <p class="omm-help omm-text-center" role="status">아직 선택하지 않은 음식 <c:out value="${remainingCount}" />개</p>
            </c:when>
            <c:when test="${skippedCount gt 0}">
                <section class="omm-card omm-empty-state">
                <img src="<c:url value='/images/omm/rice-logo.svg' />" alt="">
                <h2>이번에 볼 음식을 모두 확인했어요.</h2>
                <p>건너뛴 음식 <c:out value="${skippedCount}" />개를 다시 선택할 수 있어요.</p>
                </section>
            </c:when>
            <c:otherwise>
                <section class="omm-card omm-empty-state">
                <img src="<c:url value='/images/omm/rice-logo.svg' />" alt="">
                <h2>지금 선택할 음식이 없어요.</h2>
                <p>모든 음식의 취향을 선택했거나, 아직 등록된 음식이 없어요.</p>
                <a class="omm-button omm-button-outline omm-button-wide" href="<c:url value='/preference/quick' />">새 음식 확인하기</a>
                </section>
            </c:otherwise>
        </c:choose>

        <c:if test="${not loadFailed and skippedCount gt 0}">
            <form method="post" action="<c:url value='/preference/quick' />">
                <input type="hidden" name="token" value="<c:out value='${token}' />">
                <button class="omm-button omm-button-outline omm-button-wide" type="submit" name="choice" value="restart">건너뛴 음식 다시 보기</button>
            </form>
        </c:if>
    </main>
    <c:set var="ommCurrentPage" value="preference" />
    <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
