<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 오늘의 추천</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <header class="omm-header omm-header-centered">
            <a class="omm-icon-button omm-icon-button-plain" href="<c:url value='/group' />" aria-label="멤버 선택으로 돌아가기">
                <svg class="omm-icon" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#arrow-left" /></svg>
            </a>
            <p class="omm-header-title">오늘의 추천</p>
            <img class="omm-header-mark" src="<c:url value='/images/omm/rice-logo.svg' />" alt="">
        </header>

        <main id="main-content" class="omm-main omm-stack-lg">
            <div class="omm-page-heading">
                <p class="omm-eyebrow">취향을 모아 찾은 메뉴</p>
                <h1>우리의 오늘 한 끼는?</h1>
                <p>함께 먹는 사람들의 취향을 담았어요.</p>
            </div>

            <c:choose>
                <c:when test="${not empty food}">
                    <article class="omm-card omm-recommendation" aria-labelledby="food-heading">
                        <div class="omm-food-visual">
                            <span class="omm-badge omm-badge-solid omm-pick-badge">오늘의 PICK</span>
                            <c:choose>
                                <c:when test="${not empty foodImage}">
                                    <img class="omm-food-image" src="data:image/${foodImageType};base64,${foodImage}" alt="<c:out value='${food.foodName}' />">
                                </c:when>
                                <c:otherwise>
                                    <img class="omm-food-placeholder" src="<c:url value='/images/omm/rice-bowl.svg' />" alt="음식 이미지 대신 표시한 밥그릇 일러스트">
                                </c:otherwise>
                            </c:choose>
                        </div>
                        <div class="omm-food-content omm-stack">
                            <div class="omm-food-title-row">
                                <h2 id="food-heading"><c:out value="${food.foodName}" /></h2>
                                <span class="omm-badge">
                                    <c:choose>
                                        <c:when test="${food.foodCategory eq 'KOR'}">한식</c:when>
                                        <c:when test="${food.foodCategory eq 'JPN'}">일식</c:when>
                                        <c:when test="${food.foodCategory eq 'CHN'}">중식</c:when>
                                        <c:when test="${food.foodCategory eq 'WES'}">양식</c:when>
                                        <c:when test="${food.foodCategory eq 'ASN'}">아시안</c:when>
                                        <c:when test="${food.foodCategory eq 'ETC'}">기타</c:when>
                                        <c:otherwise><c:out value="${food.foodCategory}" /></c:otherwise>
                                    </c:choose>
                                </span>
                            </div>
                            <p class="omm-muted">오늘은 이 메뉴, 어떠세요?</p>
                            <c:if test="${food.foodCalories gt 0}"><p class="omm-food-calories"><c:out value="${food.foodCalories}" /> kcal</p></c:if>
                        </div>
                    </article>

                    <c:if test="${hasOtherFood}">
                        <section class="omm-stack" aria-labelledby="other-food-heading">
                            <h2 id="other-food-heading" class="omm-section-title">다른 메뉴도 살펴보세요</h2>
                            <div class="omm-alternatives">
                                <c:forEach var="otherFood" items="${recommendedFoods}" varStatus="foodStatus">
                                    <c:if test="${foodStatus.index ge nextIndex and foodStatus.index lt nextIndex + 2}">
                                        <form method="post" action="<c:url value='/recommend/result' />">
                                            <input type="hidden" name="index" value="${foodStatus.index}">
                                            <button class="omm-card omm-alternative" type="submit">
                                                <img src="<c:url value='/images/omm/rice-bowl.svg' />" alt="">
                                                <span><c:out value="${otherFood.foodName}" /></span>
                                            </button>
                                        </form>
                                    </c:if>
                                </c:forEach>
                            </div>
                        </section>
                    </c:if>

                    <div class="omm-stack">
                        <button class="omm-button omm-button-primary omm-button-wide" type="button" disabled aria-describedby="foodlog-notice">맛있게 잘 먹었습니다!</button>
                        <p id="foodlog-notice" class="omm-help omm-text-center">이 화면에서 식사 기록을 저장하는 기능은 준비 중이에요.</p>
                        <form method="post" action="<c:url value='/recommend/result' />">
                            <input type="hidden" name="index" value="${nextIndex}">
                            <button class="omm-button omm-button-outline omm-button-wide" type="submit" <c:if test="${not hasOtherFood}">disabled</c:if>>
                                <svg class="omm-icon omm-icon-small" aria-hidden="true"><use href="<c:url value='/images/omm/icons.svg' />#refresh" /></svg>
                                다른 음식 보기
                            </button>
                        </form>
                        <c:if test="${not hasOtherFood}"><p class="omm-help omm-text-center">추천 메뉴를 모두 살펴봤어요.</p></c:if>
                        <a class="omm-text-link" href="<c:url value='/group' />">멤버와 추천 조건 다시 선택하기</a>
                    </div>
                </c:when>
                <c:otherwise>
                    <section class="omm-card omm-empty-state" aria-labelledby="empty-heading">
                        <img src="<c:url value='/images/omm/rice-logo.svg' />" alt="">
                        <h2 id="empty-heading">아직 딱 맞는 메뉴가 없어요</h2>
                        <p>최근 음식 제외 기간이나 멤버 구성을<br>바꾸고 다시 추천받아 보세요.</p>
                        <a class="omm-button omm-button-primary omm-button-wide" href="<c:url value='/group' />">추천 조건 바꾸기</a>
                    </section>
                </c:otherwise>
            </c:choose>
        </main>
        <c:set var="ommCurrentPage" value="recommendation" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
