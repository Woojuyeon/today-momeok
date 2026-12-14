<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 로그인</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <main id="main-content" class="omm-main omm-stack-lg omm-auth-main">

<section class="omm-auth-intro">
    <img src="<c:url value='/images/omm/rice-logo.svg' />" alt="오늘 뭐 먹지 밥그릇 로고">
    <p class="omm-eyebrow">함께 고르는 오늘의 한 끼</p>
    <h1>오늘 뭐 먹지?</h1>
    <p>취향을 나누고, 맛있는 하루를 시작해요.</p>
</section>
<form class="omm-card omm-card-padded omm-stack-lg" name="loginForm" method="POST" action="<c:url value='/login' />">
    <div class="omm-field">
        <label class="omm-label" for="userId">아이디</label>
        <input class="omm-input" type="text" id="userId" name="userId" autocomplete="username" placeholder="아이디를 입력해 주세요">
    </div>
    <div class="omm-field">
        <label class="omm-label" for="password">비밀번호</label>
        <input class="omm-input" type="password" id="password" name="password" autocomplete="current-password" placeholder="비밀번호를 입력해 주세요">
    </div>
    <c:if test="${loginFailed}"><p class="omm-alert" role="alert"><c:out value="${errorMessage}" /></p></c:if>
    <button class="omm-button omm-button-primary omm-button-wide" type="submit">로그인</button>
</form>
<p class="omm-help omm-text-center">오늘 뭐 먹지가 처음이신가요?</p>
<a class="omm-button omm-button-outline omm-button-wide" href="<c:url value='/user/register' />">회원가입</a>
        </main>
    </div>
</body>
</html>
