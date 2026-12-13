# 오늘 뭐 먹지 공통 UI 적용 방법

공통 스타일은 `src/main/webapp/css/omm.css` 한 파일에서 관리합니다. 홈·함께 먹기·추천 결과에 이어 계정·음식·취향·그룹 즐겨찾기·커뮤니티의 모든 화면 JSP에 적용했습니다. 로그인으로 이동만 하는 `index.jsp`에는 화면이 없어 스타일을 추가하지 않았습니다. 기존 `user.css`, `community.css`는 파일을 보존하되 JSP에서 불러오지 않습니다.

## 다른 JSP에 적용하기

페이지에서 Jakarta JSTL을 선언하고 `<head>` 안에 공통 설정을 포함합니다. JSP마다 CSS나 글꼴 설정을 복사할 필요가 없습니다.

```jsp
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 화면 이름</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
</head>
<body class="omm">
    <div class="omm-app">
        <main class="omm-main omm-stack-lg">
            <h1>화면 제목</h1>
            <section class="omm-card omm-card-padded omm-stack">
                <h2 class="omm-section-title">내용 제목</h2>
                <!-- 기존 JSTL과 form의 action, method, name을 유지합니다. -->
            </section>
        </main>
        <c:set var="ommCurrentPage" value="food" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
```

`ommCurrentPage`는 `home`, `food`, `preference`, `my` 중 현재 화면에 맞는 값을 사용합니다. 하단 메뉴가 필요 없는 로그인·회원가입 화면은 하단 include를 생략합니다. 추천 흐름과 기존 커뮤니티 화면은 각각 `group`, `recommendation`, `community`를 사용하고 메뉴를 강조하지 않습니다.

공통 head에는 모바일 viewport, 테마 색상, 파비콘, CSS가 포함됩니다. 이미 작성한 화면에 viewport가 있다면 중복 없이 한 번만 남겨 주세요. `c:url`을 사용하므로 `/Today-Momeok` 같은 배포 경로가 달라져도 링크가 유지됩니다.

## 공통 클래스

| 용도 | 클래스 |
| --- | --- |
| 화면 스타일 시작 | `body.omm` |
| 모바일 중심 화면 틀 | `omm-app` |
| 본문 여백 | `omm-main` |
| 세로 배치 / 간격 12px, 24px | `omm-stack`, `omm-stack-lg` |
| 카드 / 카드 안쪽 여백 | `omm-card`, `omm-card-padded` |
| 기본 버튼 | `omm-button` |
| 주 버튼 / 테두리 버튼 | `omm-button-primary`, `omm-button-outline` |
| 전체 너비 버튼 | `omm-button-wide` |
| 입력창 / 가로 입력·버튼 묶음 | `omm-input`, `omm-input-row` |
| 입력 라벨 | `omm-label` |
| 분류 배지 / 진한 배지 | `omm-badge`, `omm-badge-solid` |
| 부제목 / 보조 문구 / 오류 | `omm-section-title`, `omm-help`, `omm-alert` |
| 아이콘 24px / 20px | `omm-icon`, `omm-icon-small` |
| 라벨과 입력창 세로 묶음 | `omm-field` |
| 여러 버튼 가로 배치 | `omm-actions` |
| 작은 버튼 / 삭제 버튼 | `omm-button-small`, `omm-button-danger` |
| 취향 탭 / 체크박스 카드 | `omm-tabs`, `omm-choice` |
| 태그 목록 / 메뉴 목록 | `omm-chips`, `omm-menu-list` |
| 프로필 카드 / 프로필 사진 | `omm-profile`, `omm-profile-image` |
| 하단 버튼을 유지하는 화면 / 하단 묶음 / 버튼 영역 | `omm-app-with-dock`, `omm-bottom-dock`, `omm-action-bar` |

```jsp
<label class="omm-label" for="exampleName">이름</label>
<input class="omm-input" id="exampleName" name="name" type="text">
<button class="omm-button omm-button-primary omm-button-wide" type="submit">저장하기</button>
```

버튼 대신 화면 이동을 할 때는 같은 버튼 클래스를 `<a href="...">`에 사용합니다. 비활성 기능은 `button`의 `disabled` 속성을 유지합니다. 오류 메시지에는 `role="alert"`를 사용합니다. 사용자·음식 이름은 기존 화면처럼 `c:out`으로 출력합니다.

좋아하는 음식·싫어하는 음식 추가 화면은 `omm-app`에 `omm-app-with-dock`를 함께 지정합니다. 페이지 전체가 스크롤되며, `position: fixed`인 `omm-bottom-dock` 안에 추가 버튼과 메뉴를 함께 배치해 화면 하단에 고정합니다. 폼 바깥의 추가 버튼은 `form="omm-preference-add-form"`으로 기존 추가 폼에 연결합니다. 화면 틀 하단에 160px과 기기 안전 영역만큼 여백을 확보해 마지막 음식이 가려지지 않도록 합니다. 결과가 없을 때는 추가 버튼을 숨깁니다.

## 색상·글꼴·아이콘 관리

`omm.css`의 `.omm` 변수에서 오렌지 `--omm-primary: #E06623`, 크림 배경 `--omm-background: #FFF9F2`, 살구색 `--omm-apricot: #FFE6D2` 등을 수정할 수 있습니다. 작은 글씨와 흰색 버튼 글자의 대비를 위해 `--omm-primary-strong`과 버튼 배경에는 더 진한 오렌지를 사용합니다.

글꼴은 `fonts/omm/`의 로컬 Pretendard Regular·SemiBold·Bold를 사용하며 CDN이나 React, Tailwind 설치가 필요하지 않습니다. 브랜드 로고는 제공된 `foods/Rice 2.svg`를 **내용 변경 없이** `images/omm/rice-logo.svg`로 복사했습니다. 음식 사진이 없으면 `Rice bowl 1.svg`의 복사본 `rice-bowl.svg`를 대체 일러스트로 사용합니다.

메뉴 등 공통 선 아이콘은 `images/omm/icons.svg`에서 관리합니다.

```jsp
<svg class="omm-icon" aria-hidden="true">
    <use href="<c:url value='/images/omm/icons.svg' />#search" />
</svg>
```

아이콘 이름은 `home`, `search`, `heart`, `user`, `users`, `arrow-left`, `arrow-right`, `chevron-right`, `link`, `sparkle`, `refresh`입니다. 아이콘만 있는 링크·버튼에는 `aria-label`로 기능을 설명합니다.

## 함께 작업할 때

- JSP 내부 `<style>`이나 화면별 새 CSS 대신 `omm.css`에 재사용할 클래스를 추가합니다.
- 클래스는 `omm-`로 시작합니다. 기존 다른 화면에 영향을 주지 않도록 기본 요소 설정은 `.omm` 아래에만 둡니다.
- 다른 페이지도 색상·간격을 직접 반복해서 쓰기보다 공통 변수와 클래스를 사용합니다.
- 기존 CSS를 함께 쓰는 화면은 충돌을 확인하고, 해당 화면을 전환할 때 중복 스타일을 정리합니다.
- 320px·390px·넓은 화면에서 가로 스크롤, 긴 이름, 여러 멤버, 사진 없음, 추천 결과 없음 상태를 확인합니다.

## 공통 JSP 조각

- `common/page-header.jspf`: `ommPageTitle`, `ommBackPath`를 지정해 상단 제목과 돌아가기 링크를 재사용합니다.
- `common/avatar.jspf`: `ommAvatarUserId`, `ommAvatarClass`를 지정해 원형 프로필 사진을 재사용합니다. 요청 속성 `profileImageSources`에 해당 ID의 사진이 없으면 기본 사용자 아이콘을 표시합니다. 작은 그룹 배지에는 `omm-avatar-small`, 홈 버튼에는 `omm-avatar-header`를 사용합니다.
- `common/food-search-form.jspf`: `ommSearchAction`을 지정해 음식·취향 검색 폼을 재사용합니다. 입력 이름은 `foodName`, `foodCategory`이며 검색 조건은 요청 파라미터로 유지합니다. 게스트 화면은 `ommSearchToken`도 지정해 검색 후 초대 토큰을 유지합니다. 일반 화면에서는 지정하지 않습니다.
- `common/guest-header.jspf`: 비회원용 헤더입니다. `ommGuestPageTitle`로 제목을, `ommGuestBackUrl`로 토큰을 포함한 이전 화면 주소를 전달합니다. 로그인 사용자용 홈 링크나 하단 메뉴를 포함하지 않습니다.
- `common/food-category-options.jspf`: `ommSelectedCategory`를 지정해 음식 분류 선택지를 재사용합니다.
- `common/food-category-label.jspf`: `ommCategory`를 지정해 분류 코드를 한글로 표시합니다.
- `common/alerts.jspf`: `errorMessage`, `duplicateMessage`가 있으면 안내합니다.
- `common/preference-food-choices.jspf`: 좋아하는 음식·싫어하는 음식 추가 화면이 같은 2열 체크박스 목록을 사용합니다. 두 화면 모두 검색어 없이 들어가도 이미 등록한 음식을 제외한 목록을 조회합니다.
- `food/foodlist.jsp`: 검색 화면 안에 포함되는 목록이므로 독립적인 HTML 문서나 CSS 링크를 넣지 않습니다.
- `favoritegroup/group-items.jspf`: 즐겨찾기 화면과 독립 목록 화면이 같은 목록을 포함합니다. 독립 목록에 접근해도 완전한 HTML 화면이 표시됩니다.

공통 UI 적용은 화면 구조와 CSS를 중심으로 진행했습니다. 음식 찾기 목록의 사진 미리보기는 `FoodSearchController`에서 검색 결과에 포함된 사진을 `foodImageSources` 요청 속성(음식 ID → 이미지 data URI)으로 전달합니다. JPEG·PNG·GIF·BMP를 지원하며 사진이 없거나 지원하지 않는 확장자이면 기본 밥그릇 일러스트를 표시합니다. 음식 미리보기의 추가 DB 조회는 발생하지 않습니다. 추천 알고리즘은 변경하지 않았습니다.

홈의 오늘의 추천 음식은 develop의 #55를 반영합니다. `MainViewController`에서 기존 프로필 사진 준비와 오늘의 추천 음식·사진 전달을 함께 수행합니다. `mainview.jsp` 상단의 기존 배너 자리에 `recommendation/todayfood.jsp`를 한 번 포함하며, 이 조각은 공통 추천 카드 스타일을 사용합니다. 음식 이름·분류·칼로리와 사진을 표시하고, 사진이나 추천 음식이 없으면 대체 화면을 표시합니다. `RecommendationManager`의 추천·캐시 로직은 develop 그대로 유지합니다.

간편 선호도(`/preference/quick`)는 홈과 좋아하는 음식·싫어하는 음식 화면에서 진입합니다. `quickPreference.jsp`도 공통 헤더·하단 메뉴와 `omm.css`를 사용합니다. `.omm-quick-actions`가 좋아요·싫어요·건너뛰기 버튼을 모바일에서도 세 칸으로 표시합니다. 폼의 `choice`, `foodId`, `token`은 저장·중복 제출 방지에 필요하므로 유지해주세요. 추천 결과 화면의 ‘다른 메뉴도 살펴보세요’ 목록은 제거하고 기존 ‘다른 음식 보기’ 버튼을 사용합니다.

DAO·Mapper·UserManager는 develop의 코드를 기준으로 사용하며, 식사 기록 관련 기능은 #56의 코드를 그대로 반영했습니다. 프로필 사진은 `ProfileImageView.prepare(request, userIds)`에서 중복 ID를 제거하고 기존 `UserManager.getUser(userId)`로 각 사용자를 조회한 뒤 `profileImageSources`에 전달합니다. 별도의 프로필 조회 SQL은 추가하지 않습니다. 마이페이지와 홈은 로그인 사용자, 함께 먹기는 현재 그룹 멤버, 즐겨찾기는 표시할 모든 그룹의 멤버 ID를 전달합니다. 사진을 세션에 저장하지 않아 기존에 생성한 그룹에도 적용됩니다. 함께 먹기에서 입력 오류로 화면이 다시 표시될 때도 같은 처리를 합니다. 내 정보 설정은 develop #57의 `imageData`·`imageExt`를 사용하고, `userName`·`password`·`age`·`gender`·`image`와 `multipart/form-data`를 유지합니다. 저장 시 비밀번호는 직접 입력하며 기존 비밀번호를 HTML에 넣지 않습니다.

공통 head의 CSS 주소에는 `v` 파라미터를 붙여 이전 파일이 브라우저 캐시에 남지 않도록 합니다. CSS 변경을 배포할 때 이 버전도 갱신합니다. Eclipse에서 외부 편집 내용을 실행 서버에 반영하려면 프로젝트 Refresh 후 Servers의 Publish를 실행합니다. Java 변경이 바로 반영되지 않으면 Tomcat을 재시작합니다.

함께 먹기의 멤버 삭제는 develop에 반영된 #53의 `/group/deletemember` POST 요청에 연결했습니다. 로그인한 사용자에게는 삭제 버튼을 표시하지 않고, 다른 멤버에게는 공통 `omm-button omm-button-small omm-button-danger` 스타일을 적용합니다. 성공하면 그룹 화면을 다시 조회하고, 삭제 실패로 같은 화면을 표시할 때도 `ProfileImageView.prepare`로 남은 멤버의 프로필 사진을 준비합니다.

develop의 #51 게스트 초대 링크와 게스트 목록, #52 그룹 즐겨찾기 생성을 공통 화면에 연결했습니다. 즐겨찾기 생성 화면은 develop의 검색·멤버 추가·멤버 삭제·그룹 생성 요청 주소와 파라미터를 유지합니다. 그룹 즐겨찾기 수정·삭제는 기존처럼 비활성 상태입니다. 그룹 수정 JSP에는 준비 중 안내만 넣었습니다. 홈의 취향 메뉴는 구현된 좋아하는 음식 목록으로 연결합니다. 기존 커뮤니티 JSP는 스타일만 연결했으며, 해당 컨트롤러나 이동 경로를 새로 구현하지는 않았습니다.

## develop·PR 통합 시 확인

- 개발 전 최신 develop을 pull하고 이 문서의 공통 스타일 규칙을 확인해주세요. 다른 기능 PR을 합친 뒤에도 폼 주소·입력값·토큰을 유지합니다.
- #56(`54580ec`)의 식사 기록 저장은 `/user/foodlog` POST와 `foodId`, 세션의 `group`을 사용합니다. 추천 결과의 저장 버튼에 공통 버튼 스타일을 적용했고, 기록 목록은 날짜·음식 이름·함께 먹은 사람을 표시합니다. 저장 트랜잭션은 PR의 DAO·Manager·MyBatisSessions 코드를 사용합니다.
- #58(`c9b29ba`)의 간편 선호도 저장·건너뛰기 로직을 사용합니다. 홈·마이페이지·좋아하는 음식·싫어하는 음식의 진입 링크는 `from`으로 출발 경로를 전달합니다. 컨트롤러는 이 네 경로만 허용하며, 저장·건너뛰기 후 리다이렉트에서도 경로를 유지합니다. 간편 선호도 내부의 재시작·다시 불러오기 링크와 폼도 `quickPreferenceUrl`을 사용해야 돌아가기 대상이 유지됩니다. 직접 접속하거나 허용되지 않은 경로를 전달하면 홈으로 돌아갑니다. 홈의 추천 진입은 ‘메뉴 추천받기’ 하나로 유지하고 중복 ‘함께 먹기’ 카드는 표시하지 않습니다.
- 기능 PR과 CSS PR이 같은 JSP를 수정하므로 자동 병합 충돌은 생길 수 있습니다. #56·#58을 먼저 develop에 합친 뒤 CSS 브랜치에 최신 develop을 반영하는 순서를 권장합니다. 충돌을 해결할 때 기능 PR의 요청 계약과 이 브랜치의 공통 화면을 함께 유지해주세요. 이 작업에서는 PR 병합·커밋·푸시를 실행하지 않습니다.

현재 받은 커밋으로 파일별 3-way 병합을 검사하면 다음 8개 JSP에 충돌이 예상됩니다. 아래 화면에는 양쪽 변경 내용을 함께 반영했습니다. 실제 병합 때도 최신 기능 PR에 추가 수정이 없는지 비교한 뒤 해결해주세요. Java·Mapper는 이 검사에서 충돌이 발생하지 않았습니다.

| 기준 | 예상 충돌 JSP (`WEB-INF/` 아래) | 유지할 기능 |
| --- | --- | --- |
| develop `049429b` | `user/usersetting.jsp` | 이름·비밀번호·나이·성별·사진 업로드 |
| #56 `54580ec` | `recommendation/recommandation.jsp`, `user/foodlog.jsp` | 선택한 음식 저장 POST·날짜·함께 먹은 사람 |
| #58 `c9b29ba` | `mainview.jsp`, `preference/likeFood.jsp`, `preference/hateFood.jsp`, `preference/quickPreference.jsp`, `user/userMenu.jsp` | 간편 선호도 진입 링크·저장·건너뛰기·토큰 |

## 게스트 초대 화면

게스트 참여·초대 링크·호불호 목록·호불호 추가·참여 완료·초대 만료 화면도 `omm.css`를 사용합니다. 비회원이 이용하는 화면에는 로그인 메뉴를 표시하지 않으며, 초대 링크를 생성하는 호스트 화면만 기존 헤더와 하단 메뉴를 사용합니다.

- 게스트 화면의 링크와 GET/POST 폼에서 `token`을 제거하지 않습니다. 음식 저장·삭제의 `foodId`, 검색의 `foodName`·`foodCategory`, 참여 저장의 `name`도 develop과 동일하게 유지합니다.
- 호불호 추가 화면은 기존 2열 체크박스 조각을 재사용합니다. `omm-app-with-guest-dock`은 하단 추가 버튼이 마지막 음식을 가리지 않도록 여백을 확보합니다. 폼 바깥의 추가 버튼은 `form="omm-guest-preference-add-form"`으로 저장 폼에 연결합니다.
- 링크 복사는 `js/guest-invitation.js`가 처리합니다. Clipboard API를 사용할 수 없으면 링크를 선택하고 복사를 시도하며, 자동 복사가 실패하면 직접 복사할 수 있도록 안내합니다.
- 좋아요·싫어요 전환, 검색, 삭제 오류, 참여 완료, 만료된 링크에서도 공통 디자인과 초대 흐름이 유지되는지 확인합니다.
