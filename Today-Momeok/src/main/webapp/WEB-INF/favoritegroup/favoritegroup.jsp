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
    <div id="favoriteGroupList" aria-live="polite">목록을 불러오는 중입니다.</div>

    <button type="button" disabled>+ 추가하기</button>
    <button type="button" disabled>저장하기</button>

    <script>
        const list = document.getElementById("favoriteGroupList");
        fetch("<c:url value='/favoritegroup/list' />")
            .then(response => {
                if (response.redirected) {
                    window.location.replace(response.url);
                    return;
                }
                if (!response.ok) {
                    throw new Error(response.status);
                }
                return response.text();
            })
            .then(html => {
                if (html !== undefined) {
                    list.innerHTML = html;
                }
            })
            .catch(() => {
                list.textContent = "그룹 즐겨찾기 목록을 불러오지 못했습니다.";
            });
    </script>
</body>
</html>
