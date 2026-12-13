<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 커뮤니티</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
<script>
    function communityRemove() {
        return confirm("정말 삭제하시겠습니까?");
    }
  </script>
</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="커뮤니티" />
        <c:set var="ommBackPath" value="/main" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg omm-legacy">


  <div class="title">
    <span>커뮤니티 관리 - 상세정보</span>
  </div>
  <div class="omm-table-scroll"><table class="cTable">
    <tr>
      <th>커뮤니티 ID</th>
      <td>${community.id}</td>
    </tr>
    <tr>
      <th>이름</th>
      <td>${community.name}</td>
    </tr>
    <tr>
      <th>설명</th>
      <td>${community.description}</td>
    </tr>
    <tr>
      <th>개설일자</th>
      <td>${community.startDate}</td>
    </tr>
    <tr>
      <th>회원 수</th>
      <td>${community.numOfMembers}</td>
    </tr>
    <tr>
      <th>회장</th>
      <td><a href="<c:url value='/user/view'>
                     <c:param name='userId' value='${community.chairId}'/>
                    </c:url>">
          ${community.chairId}</a></td>
    </tr>
    <tr>
      <th>회원</th>
      <td>
        <c:forEach var="member" items="${community.memberList}">
          <a href="<c:url value='/user/view'>
                     <c:param name='userId' value='${member.userId}'/>
                   </c:url>">
          ${member.userId}</a> &nbsp;
        </c:forEach>
      </td>
    </tr>
  </table></div>
  <div class="buttons">
    <a class="btn"
      href="<c:url value='/community/update'>
               <c:param name='commId' value='${community.id}'/>
            </c:url>">수정</a>
    <a class="btn"
      href="<c:url value='/community/delete'>
               <c:param name='commId' value='${community.id}'/>
            </c:url>"
      onclick="return communityRemove();">삭제</a>
    <a class="btn" href="<c:url value='/community/list'/>">커뮤니티 목록</a>
  </div>

  <c:if test="${updateFailed || deleteFailed}">
    <!-- 수정/삭제가 실패한 경우 exception 객체에 저장된 오류 메시지를 출력 -->
    <div class="errmsg">${exception.getMessage()}</div>
  </c:if>

        </main>
        <c:set var="ommCurrentPage" value="community" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
