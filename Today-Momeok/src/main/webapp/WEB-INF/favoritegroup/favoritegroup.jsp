<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>그룹 즐겨찾기</title>
</head>
<body>
    <form method="get" action="<c:url value='/user/menu' />">
        <button type="submit">뒤로가기</button>
    </form>

    <h2>그룹 즐겨찾기</h2>
    <jsp:include page="favoritegrouplist.jsp" />

    <form method="get" action="<c:url value='/favoritegroup/create' />">
        <button type="submit">+ 추가하기</button>
    </form>
    <button type="submit" form="deleteFavorites" name="action" value="save"
            ${empty pendingGroupIds ? 'disabled' : ''}>저장하기</button>
</body>
</html>
