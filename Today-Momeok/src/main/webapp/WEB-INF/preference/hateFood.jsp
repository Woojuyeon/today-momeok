<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>싫어하는 음식</title>
</head>
<body>
    <a href="<c:url value="/user/menu"/>">돌아가기</a>
    <h1>싫어하는 음식</h1>
    <c:url var="hateQuickPreferenceUrl" value="/preference/quick"><c:param name="from" value="/preference/hate" /></c:url>
    <a href="${hateQuickPreferenceUrl}">간편 선호도</a>
    <a href="<c:url value="/hate/add"/>">음식 추가</a>

    <form action="<c:url value="/hate"/>" method="get">
        <label for="foodName">검색</label>
        <input type="text" id="foodName" name="foodName" value="<c:out value="${param.foodName}"/>">

        <label for="foodCategory">카테고리</label>
        <select id="foodCategory" name="foodCategory">
            <option value="">전체</option>
            <option value="ASN" ${param.foodCategory eq 'ASN' ? 'selected' : ''}>아시아</option>
            <option value="CHN" ${param.foodCategory eq 'CHN' ? 'selected' : ''}>중식</option>
            <option value="ETC" ${param.foodCategory eq 'ETC' ? 'selected' : ''}>기타</option>
            <option value="JPN" ${param.foodCategory eq 'JPN' ? 'selected' : ''}>일식</option>
            <option value="KOR" ${param.foodCategory eq 'KOR' ? 'selected' : ''}>한식</option>
            <option value="WES" ${param.foodCategory eq 'WES' ? 'selected' : ''}>양식</option>
        </select>
        <button type="submit">검색</button>
    </form>

    <c:if test="${not empty errorMessage}">
        <p role="alert"><c:out value="${errorMessage}"/></p>
    </c:if>

    <c:choose>
        <c:when test="${empty foods}">
            <p>표시할 싫어하는 음식이 없습니다.</p>
        </c:when>
        <c:otherwise>
            <ul>
                <c:forEach var="food" items="${foods}">
                    <li>
                        <form action="<c:url value="/preference/hate/delete"/>" method="post">
                            <input type="hidden" name="foodId" value="${food.foodId}">
                            <c:url var="foodDetailUrl" value="/food/detail">
                                <c:param name="foodId" value="${food.foodId}"/>
                                <c:param name="from" value="hate"/>
                                <c:param name="foodName" value="${param.foodName}"/>
                                <c:param name="foodCategory" value="${param.foodCategory}"/>
                            </c:url>
                            <c:out value="${food.foodName}"/>
                            <a href="${foodDetailUrl}">자세히보기</a>
                            <button type="submit" aria-label="<c:out value="${food.foodName}"/> 삭제">×</button>
                        </form>
                    </li>
                </c:forEach>
            </ul>
        </c:otherwise>
    </c:choose>
</body>
</html>
