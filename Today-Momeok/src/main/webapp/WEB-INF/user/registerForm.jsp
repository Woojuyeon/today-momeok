<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 회원가입</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
<script>
    function userCreate() {
        let form = document.registerForm;

        if (form.userId.value == "") {
            alert("아이디가 비어있습니다.");
            form.userId.focus();
            return false;
        }
        if (form.password.value == "") {
            alert("비밀번호가 비어있습니다.");
            form.password.focus();
            return false;
        }
        if (form.name.value == "") {
            alert("이름이 비어있습니다.");
            form.password.focus();
            return false;
        }
        if (form.age.value == "") {
            alert("나이가 비어있습니다.");
            form.password.focus();
            return false;
        }
        if (form.age.value == "") {
            alert("나이가 비어있습니다.");
            form.password.focus();
            return false;
        }
        if (isNaN(form.age.value)) {
            alert("숫자만 입력해주세요.");
            form.age.focus();
            return false;
        }
        
        form.submit();
    }
  </script>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="회원가입" />
        <c:set var="ommBackPath" value="/login" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg">
<div class="omm-page-heading"><h1>회원가입</h1><p>나만의 취향으로 한 끼를 골라보세요.</p></div>

<form class="omm-card omm-card-padded omm-stack" name="registerForm" method="POST" enctype="multipart/form-data" action="<c:url value='/user/register' />">
    <div class="omm-field"><label class="omm-label" for="userId">아이디</label><input class="omm-input" type="text" id="userId" name="userId" placeholder="10자리 미만의 영문, 숫자로 입력해주세요." maxlength="10" autocomplete="username"></div>
    <div class="omm-field"><label class="omm-label" for="password">비밀번호</label><input class="omm-input" type="password" id="password" name="password" placeholder="20자리 미만의 비밀번호를 입력해주세요." maxlength="20" autocomplete="new-password"></div>
    <div class="omm-field"><label class="omm-label" for="name">이름</label><input class="omm-input" type="text" id="name" name="name" placeholder="이름을 입력해주세요." autocomplete="name"></div>
    <div class="omm-field"><label class="omm-label" for="age">나이</label><input class="omm-input" type="text" id="age" name="age" placeholder="나이를 입력해주세요." maxlength="3" inputmode="numeric"></div>
    <div class="omm-field"><label class="omm-label" for="gender">성별</label><select class="omm-input" id="gender" name="gender"><option value="M">남자</option><option value="F">여자</option></select></div>
    <div class="omm-field"><label class="omm-label" for="image">프로필 이미지</label><input class="omm-input" type="file" id="image" name="image"></div>
    <c:if test="${registerFailed}"><p class="omm-alert" role="alert">이미 존재하는 사용자입니다.</p></c:if>
    <button class="omm-button omm-button-primary omm-button-wide" type="button" onclick="userCreate()">회원가입</button>
</form>
<a class="omm-text-link" href="<c:url value='/login' />">로그인으로 돌아가기</a>
        </main>
    </div>
</body>
</html>
