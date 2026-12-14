# 공통 UI 적용 가이드

**작업을 시작하기 전에 최신 develop을 pull하고 이 문서를 확인해주세요.**

이번 변경은 공통 리소스를 먼저 공유하는 작업입니다. 기존 JSP 화면을 자동으로 바꾸지 않습니다. 각자 담당 화면에서 필요한 조각과 CSS 클래스를 선택해 적용해주세요. DAO·Mapper·Manager·컨트롤러·RequestMapping·DB 스키마는 이 공통 UI를 사용하기 위해 수정할 필요가 없습니다.

## 1. 추가된 파일

경로는 `src/main/webapp/` 기준입니다.

| 경로 | 용도 |
| --- | --- |
| `css/omm.css` | 색상·폰트·레이아웃·버튼·입력창·카드 등 공통 스타일 |
| `fonts/omm/Pretendard-Regular.woff2` | 기본 글꼴, 굵기 400 |
| `fonts/omm/Pretendard-SemiBold.woff2` | 강조 글꼴, 굵기 600 |
| `fonts/omm/Pretendard-Bold.woff2` | 제목·버튼용 굵은 글꼴 |
| `images/omm/rice-logo.svg` | 로고 |
| `images/omm/rice-bowl.svg` | 음식 사진이 없을 때 사용할 일러스트 |
| `images/omm/icons.svg` | 공통 아이콘 모음 |
| `WEB-INF/common/*.jspf` | 아래에서 설명하는 재사용 JSP 조각 |

기존 `css/user.css`, `css/community.css`, 기존 이미지와 기능 화면은 변경하지 않았습니다. JavaScript 파일도 이번 묶음에는 포함하지 않습니다.

## 2. 내 JSP에 적용하는 기본 형태

아래 구조를 자기 화면에 맞게 사용합니다. JSTL의 `c` 선언은 부모 JSP에 한 번 필요합니다. 조각은 **정적 include 지시문**으로 포함합니다. `.jspf`를 주소창에서 직접 열거나 `<jsp:include>`로 실행하지 않습니다.

```jsp
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 내 화면</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="내 화면" />
        <c:set var="ommBackPath" value="/main" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>

        <main id="main-content" class="omm-main omm-stack-lg">
            <!-- 기존 화면 내용을 이 안에 배치합니다. -->
            <section class="omm-card omm-card-padded omm-stack">
                <h1 class="omm-section-title">화면 제목</h1>
                <p class="omm-help">화면 안내</p>
            </section>
        </main>

        <c:set var="ommCurrentPage" value="home" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
```

- `head.jspf`가 viewport·공통 CSS·파비콘을 연결합니다. 동일한 viewport나 CSS 링크를 중복으로 넣지 않습니다.
- `<body class="omm">`과 `.omm-app` 안에서 사용합니다. 기본 요소 스타일은 `.omm` 아래에 적용되고, 모바일 콘텐츠 너비는 최대 480px입니다.
- 기존 화면을 전환할 때 해당 JSP의 기존 CSS 링크·인라인 스타일과 겹치는지 확인합니다. 기존 CSS 파일 자체를 다른 팀원 확인 없이 삭제하거나 일괄 수정하지 않습니다.
- 공통 조각은 화면 전체를 만들지 않습니다. `html`, `body`, `.omm-app`, `main`을 중복 작성하지 않습니다.

## 3. 헤더·하단 메뉴

### 일반 헤더

`page-header.jspf`를 포함하기 전에 아래 값을 지정합니다.

| 변수 | 예시 | 의미 |
| --- | --- | --- |
| `ommPageTitle` | `음식 찾기` | 헤더 제목 |
| `ommBackPath` | `/user/menu` | 돌아가기 링크의 경로. 컨텍스트 경로를 제외하고 지정 |

돌아가기는 지정한 링크로 이동합니다. 브라우저 방문 기록을 자동으로 추적하지 않습니다. 진입 화면에 따라 돌아갈 곳이 달라지는 기능은 기존 컨트롤러·요청 파라미터에서 정한 경로를 그대로 전달합니다. 공통 UI 적용을 이유로 임의의 고정 경로로 바꾸지 않습니다.

### 하단 메뉴

`bottom-nav.jspf`는 develop에 이미 등록된 주소로 연결합니다. 포함하기 전에 `ommCurrentPage`를 지정하면 해당 메뉴가 강조됩니다.

| `ommCurrentPage` | 메뉴 | 연결 주소 |
| --- | --- | --- |
| `home` | 홈 | `/main` |
| `food` | 음식 찾기 | `/food/search` |
| `preference` | 취향 | `/preference/like` |
| `my` | 마이페이지 | `/user/menu` |

한 화면에 하단 메뉴를 한 번만 포함합니다. `.omm-app` 안에서 `main` 다음에 배치합니다. 게스트 전용 화면에는 로그인 사용자용 하단 메뉴를 무조건 붙이지 않습니다.

### 게스트 헤더

`guest-header.jspf`는 홈·마이페이지 링크 없이 제목과 선택적인 돌아가기 링크를 표시합니다.

```jsp
<c:set var="ommGuestPageTitle" value="게스트 참여" />
<c:url var="ommGuestBackUrl" value="/group/guestmember">
    <c:param name="token" value="${param.token}" />
</c:url>
<%@ include file="/WEB-INF/common/guest-header.jspf" %>
```

`ommGuestBackUrl`은 `<c:url>`로 만든 완성된 URL입니다. 돌아갈 곳이 없으면 빈 값으로 지정합니다. 초대 기능의 `token`은 기존 요청과 동일하게 유지해야 합니다.

## 4. 공통 스타일 사용 예시

| 목적 | 클래스 |
| --- | --- |
| 본문·간격 | `omm-main`, `omm-stack`, `omm-stack-lg` |
| 카드·내부 여백 | `omm-card`, `omm-card-padded` |
| 제목·보조 설명 | `omm-section-title`, `omm-help`, `omm-muted` |
| 기본 버튼 | `omm-button omm-button-primary` |
| 테두리 버튼 | `omm-button omm-button-outline` |
| 삭제 버튼 | `omm-button omm-button-danger` |
| 가로 전체·작은 버튼 | `omm-button-wide`, `omm-button-small` |
| 폼 묶음·라벨·입력창 | `omm-field`, `omm-label`, `omm-input` |
| 경고·성공 안내 | `omm-alert`, `omm-alert omm-alert-success` |
| 분류·멤버 표시 | `omm-badge`, `omm-chips` |
| 음식 사진·대체 이미지 | `omm-food-visual`, `omm-food-image`, `omm-food-placeholder` |

아래는 기존 GET 검색 폼을 스타일링하는 형태입니다. 실제 적용 시 **자기 화면의 기존 `action`, `method`, `name`, hidden 입력값을 유지**해주세요.

```jsp
<form class="omm-card omm-card-padded omm-stack"
      action="<c:url value='/food/search' />" method="get">
    <div class="omm-field">
        <label class="omm-label" for="foodName">음식 이름</label>
        <input class="omm-input" id="foodName" name="foodName"
               value="<c:out value='${param.foodName}' />">
    </div>
    <button class="omm-button omm-button-primary omm-button-wide" type="submit">
        검색
    </button>
</form>
```

색상·여백을 공통으로 바꿀 때는 `omm.css`의 `.omm`에 정의된 `--omm-*` 변수를 우선 확인합니다. 재사용할 스타일은 같은 파일에 `omm-` 접두사로 추가합니다. JSP마다 별도 CSS 파일이나 `<style>`을 늘리지 않습니다.

## 5. SVG·폰트

폰트는 `head.jspf` → `omm.css`의 `@font-face`로 연결되므로 별도 CDN이나 Java 코드가 필요 없습니다. 폰트·SVG 폴더 위치를 임의로 바꾸면 CSS 상대 경로와 아이콘 주소도 함께 변경해야 합니다.

```jsp
<svg class="omm-icon" aria-hidden="true">
    <use href="<c:url value='/images/omm/icons.svg' />#search" />
</svg>

<img src="<c:url value='/images/omm/rice-logo.svg' />" alt="오늘 뭐 먹지">

<div class="omm-food-visual">
    <img class="omm-food-placeholder"
         src="<c:url value='/images/omm/rice-bowl.svg' />" alt="음식 사진 없음">
</div>
```

사용 가능한 아이콘 ID: `home`, `search`, `heart`, `user`, `users`, `arrow-left`, `arrow-right`, `chevron-right`, `link`, `sparkle`, `refresh`.

아이콘만 있는 버튼·링크에는 `aria-label`을 붙입니다. 음식 이름·사용자 이름처럼 DB에서 가져온 텍스트는 기존처럼 `<c:out>`으로 출력합니다.

## 6. 필요한 조각만 선택하기

| 조각 | 부모 JSP에서 준비할 값 | 주의 사항 |
| --- | --- | --- |
| `head.jspf` | JSTL `c` 선언 | `<head>` 안에 한 번 포함 |
| `page-header.jspf` | `ommPageTitle`, `ommBackPath` | 제목·돌아갈 경로를 먼저 지정 |
| `bottom-nav.jspf` | `ommCurrentPage` | 위의 네 메뉴 중 하나를 지정 |
| `guest-header.jspf` | `ommGuestPageTitle`, 선택적인 `ommGuestBackUrl` | 초대 token 유지, 로그인 메뉴 없음 |
| `alerts.jspf` | 기존 `errorMessage`, `duplicateMessage` | 값이 있을 때만 표시. 새 예외 처리나 DB 조회를 하지 않음 |
| `avatar.jspf` | 선택적인 `ommAvatarImageSource`, `ommAvatarClass` | 사진이 없으면 기본 사용자 아이콘 |
| `food-category-label.jspf` | `ommCategory` | 분류 코드 → 표시용 한글 |
| `food-category-options.jspf` | 선택적인 `ommSelectedCategory` | 기존 `<select>` 안에 포함. `ASN/CHN/ETC/JPN/KOR/WES` 사용 |
| `food-search-form.jspf` | `ommSearchAction`, 선택적인 `ommSearchToken` | GET 검색용. `foodName`, `foodCategory`, 선택적 `token` 전송 |
| `preference-food-choices.jspf` | 기존 `foods` 목록 | 기존 저장 폼 안에 포함. 체크한 음식의 `foodId`를 여러 개 전송 |

`food-search-form.jspf` 자체가 `<form>`이므로 다른 폼 안에 넣지 않습니다. 같은 화면에서 여러 검색 폼을 쓰면 입력 요소 ID가 중복되므로 이 조각 대신 자기 폼에 공통 클래스를 적용합니다. POST 전용 검색처럼 요청 계약이 다른 화면에도 그대로 붙이지 않습니다.

`preference-food-choices.jspf`는 체크박스만 제공하며 저장 요청을 보내는 컨트롤러가 아닙니다. 부모 폼의 저장 주소·POST 방식·token 등은 담당 기능의 기존 코드대로 유지합니다. 이 조각을 사용하기 위해 선호도 DAO·Mapper를 바꾸지 않습니다.

### 프로필 이미지: 새 조회 코드 없이 사용하기

사진이 필요하지 않거나 기존 화면에서 이미지 데이터를 제공하지 않으면 기본 아이콘을 사용하면 됩니다.

```jsp
<c:set var="ommAvatarImageSource" value="" />
<c:set var="ommAvatarClass" value="" />
<%@ include file="/WEB-INF/common/avatar.jspf" %>
```

기존 컨트롤러가 이미 제공하는 이미지 URL 또는 검증된 `data:image/...;base64,...` 값을 `ommAvatarImageSource`에 넣으면 사진을 표시합니다. `ommAvatarClass`에 `omm-avatar-header`를 주면 작은 헤더용 크기가 됩니다.

조각은 호환용 선택 입력인 `profileImageSources[ommAvatarUserId]`도 읽을 수 있지만, 이 맵은 필수가 아닙니다. **`ProfileImageView` 같은 새 Java 헬퍼, 새 DAO 조회, 새 Mapper SQL을 추가하지 않습니다.** 반복문에서 서로 다른 사진을 표시할 때는 각 반복마다 이미지 변수를 다시 지정하거나 빈 값으로 초기화합니다.

## 7. 팀 적용·확인 순서

1. 개발 전 최신 develop을 pull하고 자기 기능 브랜치에 반영합니다.
2. 자기 JSP의 요청 주소·GET/POST 방식·입력 이름·hidden 값·request/session 속성을 먼저 확인합니다.
3. 공통 head와 화면 틀을 적용한 뒤 기존 내용에 클래스와 필요한 조각을 붙입니다.
4. 돌아가기·검색·저장·삭제·초대 token·선호도 저장 등 자기 화면의 기존 동작을 확인합니다. 적용하지 않은 다른 팀원의 JSP나 기능 코드는 수정하지 않습니다.
5. 모바일 너비에서 긴 음식 이름, 사진 없음, 빈 목록, 오류 안내, 하단 메뉴 가림 여부를 확인합니다.
6. PR에는 어떤 JSP에 스타일을 적용했는지와 확인한 기존 기능을 적습니다. 스타일 작업에 DAO·Mapper 변경이 섞이지 않았는지 확인합니다.

Eclipse에서 외부 변경 파일이 보이지 않으면 프로젝트 Refresh(F5) 후 서버 Publish를 실행합니다. CSS가 이전 모습으로 보이면 강력 새로고침을 해보세요. 공통 CSS를 변경해 배포할 때는 `head.jspf`의 `v` 값도 갱신합니다.

이 공통 파일만 가져오기 위해 기존 CSS 브랜치 전체를 merge하거나 cherry-pick하지 않습니다. 기능 화면별 CSS 적용은 이 리소스 공유 이후 각 담당자가 별도 PR로 진행합니다.
