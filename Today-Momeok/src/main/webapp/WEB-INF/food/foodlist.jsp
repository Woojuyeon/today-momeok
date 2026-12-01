<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:choose>
    <c:when test="${empty foods}">
        <p>등록된 음식이 없거나 검색 결과가 없습니다.</p>
    </c:when>

    <c:otherwise>
        <table border="1">
           

            <tbody>
                <c:forEach var="food" items="${foods}">
                    <tr>
                        <td>${food.foodName}</td>
                      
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

                        <c:if test="${requestScope.canDeleteFood}">
                            <td>
                                <form action="${pageContext.request.contextPath}/food/delete"
                                      method="POST">
                                    <input type="hidden" name="foodId" value="${food.foodId}">
                                    <button type="submit">삭제</button>
                                </form>
                            </td>
                        </c:if>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:otherwise>
</c:choose>
