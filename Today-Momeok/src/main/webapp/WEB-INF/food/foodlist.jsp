<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:choose>
    <c:when test="${empty foods}">
        <section class="omm-card omm-empty-state"><img src="<c:url value='/images/omm/rice-logo.svg' />" alt=""><h2>찾는 음식이 아직 없어요</h2><p>검색 조건을 바꾸거나 새로운 음식을 등록해 주세요.</p></section>
    </c:when>
    <c:otherwise>
        <section class="omm-stack" aria-label="음식 검색 결과">
            <c:forEach var="food" items="${foods}">
                <article class="omm-card omm-card-padded omm-stack">
                    <c:url var="foodDetailUrl" value="/food/detail"><c:param name="foodId" value="${food.foodId}" /></c:url>
                    <c:url var="foodUpdateUrl" value="/food/updatePage"><c:param name="foodId" value="${food.foodId}" /></c:url>
                    <div class="omm-food-list-heading">
                        <c:choose>
                            <c:when test="${not empty foodImageSources[food.foodId]}">
                                <img class="omm-list-thumbnail omm-list-thumbnail-photo" src="<c:out value='${foodImageSources[food.foodId]}' />" alt="<c:out value='${food.foodName}' /> 사진" width="72" height="72" loading="lazy" decoding="async">
                            </c:when>
                            <c:otherwise>
                                <img class="omm-list-thumbnail" src="<c:url value='/images/omm/rice-bowl.svg' />" alt="" width="72" height="72">
                            </c:otherwise>
                        </c:choose>
                        <div class="omm-stack">
                            <h2 class="omm-section-title"><a href="${foodDetailUrl}"><c:out value="${food.foodName}" /></a></h2>
                            <span class="omm-badge"><c:set var="ommCategory" value="${food.foodCategory}" /><%@ include file="/WEB-INF/common/food-category-label.jspf" %></span>
                        </div>
                    </div>
                    <div class="omm-actions">
                        <a class="omm-button omm-button-primary omm-button-small" href="${foodDetailUrl}">상세 보기</a>
                        <a class="omm-button omm-button-outline omm-button-small" href="${foodUpdateUrl}">수정</a>
                        <c:if test="${requestScope.canDeleteFood}">
                            <form action="<c:url value='/food/delete' />" method="POST"><input type="hidden" name="foodId" value="${food.foodId}"><button class="omm-button omm-button-danger omm-button-small" type="submit">삭제</button></form>
                        </c:if>
                    </div>
                </article>
            </c:forEach>
        </section>
    </c:otherwise>
</c:choose>
