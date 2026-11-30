<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<h3>음식 목록</h3>

<c:choose>
    <c:when test="${empty foods}">
        <p>등록된 음식이 없거나 검색 결과가 없습니다.</p>
    </c:when>

    <c:otherwise>
        <table border="1">
            <thead>
                <tr>
                    <th>음식 ID</th>
                    <th>음식 이름</th>
                    <th>카테고리</th>
                    <th>칼로리</th>
                    <th>상세</th>
                    <th>수정</th>
                    <th>삭제</th>
                </tr>
            </thead>

            <tbody>
                <c:forEach var="food" items="${foods}">
                    <tr>
                        <td>${food.foodId}</td>
                        <td>${food.foodName}</td>
                        <td>${food.foodCategory}</td>
                        <td>${food.foodCalories}</td>

                        <td>
                            <a href="${pageContext.request.contextPath}/food/detail?foodId=${food.foodId}">
                                상세
                            </a>
                        </td>

                        <td>
                            <a href="${pageContext.request.contextPath}/food/updatePage?foodId=${food.foodId}">
                                수정
                            </a>
                        </td>

                        <td>
                            <form action="${pageContext.request.contextPath}/food/delete"
                                  method="POST">
                                <input type="hidden" name="foodId" value="${food.foodId}">
                                <button type="submit">삭제</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:otherwise>
</c:choose>