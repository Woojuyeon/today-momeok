<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<section class="omm-stack" aria-labelledby="today-food-heading">
    <div class="omm-section-heading">
        <h2 id="today-food-heading" class="omm-section-title">오늘의 추천 음식</h2>
    </div>
    <c:choose>
        <c:when test="${not empty food}">
            <article class="omm-card omm-today-banner">
                <div class="omm-today-plate">
                    <img class="omm-today-plate-base" src="<c:url value='/images/omm/plate.svg' />" alt="">
                    <c:choose>
                        <c:when test="${not empty todayFoodImage}">
                            <img class="omm-today-photo" src="data:image/<c:out value='${todayFoodImageType}' />;base64,<c:out value='${todayFoodImage}' />" alt="<c:out value='${food.foodName}' />">
                        </c:when>
                        <c:otherwise>
                            <div class="omm-today-vegetables" role="img" aria-label="음식 사진 대신 브로콜리와 당근 그림">
                                <img class="omm-today-broccoli" src="<c:url value='/images/omm/broccoli.svg' />" alt="">
                                <img class="omm-today-carrot" src="<c:url value='/images/omm/carrot.svg' />" alt="">
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
                <div class="omm-today-copy omm-stack">
                    <span class="omm-badge omm-today-pick">오늘의 PICK</span>
                    <h3 class="omm-section-title"><c:out value="${food.foodName}" /></h3>
                    <div class="omm-today-meta">
                        <span class="omm-badge">
                            <c:set var="ommCategory" value="${food.foodCategory}" />
                            <%@ include file="/WEB-INF/common/food-category-label.jspf" %>
                        </span>
                        <span class="omm-help"><c:out value="${food.foodCalories}" /> kcal</span>
                    </div>
                </div>
            </article>
        </c:when>
        <c:otherwise>
            <div class="omm-card omm-empty-state">
                <img src="<c:url value='/images/omm/rice-bowl.svg' />" alt="">
                <h3>추천할 음식이 없어요</h3>
                <p>새로운 음식이 등록되면 오늘의 메뉴를 만나볼 수 있어요.</p>
            </div>
        </c:otherwise>
    </c:choose>
</section>
