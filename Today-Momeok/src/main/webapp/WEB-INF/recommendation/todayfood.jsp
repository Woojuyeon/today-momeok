<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<section class="omm-stack" aria-labelledby="today-food-heading">
    <div class="omm-section-heading">
        <h2 id="today-food-heading" class="omm-section-title">오늘의 추천 음식</h2>
        <span class="omm-badge">오늘의 PICK</span>
    </div>
    <c:choose>
        <c:when test="${not empty food}">
            <article class="omm-card omm-recommendation">
                <div class="omm-food-visual">
                    <c:choose>
                        <c:when test="${not empty todayFoodImage}">
                            <img class="omm-food-image" src="data:image/<c:out value='${todayFoodImageType}' />;base64,<c:out value='${todayFoodImage}' />" alt="<c:out value='${food.foodName}' />">
                        </c:when>
                        <c:otherwise>
                            <img class="omm-food-placeholder" src="<c:url value='/images/omm/rice-bowl.svg' />" alt="">
                        </c:otherwise>
                    </c:choose>
                </div>
                <div class="omm-food-content omm-stack">
                    <h3 class="omm-section-title"><c:out value="${food.foodName}" /></h3>
                    <div class="omm-food-title-row">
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
