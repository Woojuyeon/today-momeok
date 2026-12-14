<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 내 정보 설정</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="내 정보 설정" />
        <c:set var="ommBackPath" value="/user/menu" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
            <section class="omm-card omm-profile omm-profile-centered" aria-label="프로필 이미지">
                <c:choose>
                    <c:when test="${not empty imageData}">
                        <img class="omm-profile-image" src="data:image/<c:out value='${imageExt eq "jpg" ? "jpeg" : imageExt}' />;base64,<c:out value='${imageData}' />" alt="프로필 이미지">
                    </c:when>
                    <c:otherwise>
                        <span class="omm-avatar" aria-hidden="true"><svg class="omm-icon"><use href="<c:url value='/images/omm/icons.svg' />#user" /></svg></span>
                        <p class="omm-help">등록된 이미지가 없습니다.</p>
                    </c:otherwise>
                </c:choose>
                <strong><c:out value="${sessionScope.userId}" /></strong>
            </section>

            <%@ include file="/WEB-INF/common/alerts.jspf" %>
            <form class="omm-card omm-card-padded omm-stack-lg" method="post" action="<c:url value='/user/update' />" enctype="multipart/form-data">
                <div class="omm-field">
                    <label class="omm-label" for="userName">이름</label>
                    <input class="omm-input" type="text" id="userName" name="userName" placeholder="이름" value="<c:out value='${userName}' />" required>
                </div>
                <div class="omm-field">
                    <label class="omm-label" for="password">비밀번호</label>
                    <input class="omm-input" type="password" id="password" name="password" value="<c:out value='${password}' />" autocomplete="new-password" aria-describedby="password-help" required>
                    <p id="password-help" class="omm-help">저장할 비밀번호를 입력해주세요.</p>
                </div>
                <div class="omm-field">
                    <label class="omm-label" for="age">나이</label>
                    <input class="omm-input" type="number" id="age" name="age" placeholder="나이" value="<c:out value='${age}' />" required>
                </div>
                <div class="omm-field">
                    <label class="omm-label" for="gender">성별</label>
                    <select class="omm-input" id="gender" name="gender" required>
                        <option value="M" ${gender eq 'M' ? 'selected' : ''}>남자</option>
                        <option value="F" ${gender eq 'F' ? 'selected' : ''}>여자</option>
                    </select>
                </div>
                <div class="omm-field">
                    <label class="omm-label" for="image">프로필 이미지 변경</label>
                    <input class="omm-input" type="file" id="image" name="image" aria-describedby="image-help" accept="image/*">
                    <p id="image-help" class="omm-help">JPEG, PNG, GIF, BMP · 최대 5 MB<br>새 사진을 선택하지 않으면 기존 사진이 유지돼요.</p>
                </div>
                <button class="omm-button omm-button-primary omm-button-wide" type="submit">저장하기</button>
            </form>
            <a class="omm-text-link" href="<c:url value='/user/logout' />">로그아웃</a>
        </main>
        <c:set var="ommCurrentPage" value="my" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
