# 간편 선호도

홈 또는 사용자 메뉴의 **간편 선호도**로 진입합니다. 주소는 `/preference/quick`입니다.

- 로그인한 사용자가 아직 좋아요·싫어요를 등록하지 않은 음식을 무작위로 한 개씩 표시합니다.
- **좋아요 / 싫어요**는 기존 `like_food` / `hate_food`에 즉시 저장되며, 기존 호불호 목록과 음식 추천에 그대로 반영됩니다.
- **건너뛰기**는 DB에 저장하지 않습니다. 같은 로그인 세션에서는 다시 표시하지 않으며, **건너뛴 음식 다시 보기**로 다시 선택할 수 있습니다.
- 새로고침하면 현재 카드가 유지됩니다. 저장 후에는 리다이렉트하며, 이전 카드의 중복 제출은 다시 저장하지 않습니다.
- 이미 등록되었거나 삭제된 음식은 저장 시에도 확인합니다. 한 서버 안의 간편 선호도 저장 요청은 순서대로 처리하여 중복 선택을 방지합니다.
- 음식 사진이 없거나 지원하지 않는 확장자이면 안내 문구를 표시합니다. 선택할 음식이 없거나 모두 건너뛴 상태도 안내합니다.

## 구성

GET은 카드 조회, POST는 선택·건너뛰기·다시 보기를 처리합니다. 새 컨트롤러에서 기존 함수를 그대로 호출합니다.

- 전체 음식: `FoodManager.searchFoods(null, null)`
- 이미 등록한 음식: `PreferenceManager.getLikeFood(userId)`, `getHateFood(userId)`
- 좋아요·싫어요 저장: `PreferenceManager.addLikeFood(userId, foodId)`, `addHateFood(userId, foodId)`

전체 음식에서 이미 등록한 음식을 제외한 뒤 무작위로 선택합니다. 기존 `PreferenceManager`, `PreferenceDAO`, `PreferenceMapper.java`, `PreferenceMapper.xml`은 수정하지 않습니다. 별도 SQL이나 DB 행 잠금을 추가하지 않아, 중복 제출 제어의 범위는 같은 서버의 간편 선호도 요청입니다.

별도 테이블이나 스키마 변경은 없습니다. 홈과 좋아하는 음식·싫어하는 음식 화면의 간편 선호도 버튼으로 진입합니다. 화면은 `css/omm.css`와 공통 헤더·하단 메뉴를 사용하며, 좋아요·싫어요·건너뛰기 버튼을 한 줄에 배치합니다. 건너뛰기 상태는 세션에만 보관하므로 로그아웃하거나 세션이 만료되면 초기화됩니다.

## 검증

`src/test/java/controller/preference/QuickPreferenceControllerTest.java`는 테스트 전용 H2 DB로 실제 MyBatis 조회·저장을 검증합니다.

```bash
mvn test -Dtest=QuickPreferenceControllerTest
```

프로젝트의 `src/test/resources/context.properties`를 사용하므로 운영 DB에 접근하지 않습니다. Eclipse에서 변경 사항을 Refresh·Publish하고 필요한 경우 Tomcat을 재시작합니다.
