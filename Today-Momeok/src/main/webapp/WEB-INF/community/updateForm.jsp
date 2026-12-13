<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 커뮤니티</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>
<script>
    function commModify() {
        if (form.name.value == "") {
            alert("이름을 입력하십시오.");
            form.name.focus();
            return false;
        }
        if (form.desc.value == "") {
            alert("설명을 입력하십시오.");
            form.desc.focus();
            return false;
        }
        form.submit();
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
    <span>커뮤니티 관리 - 수정</span>
  </div>
  <!-- Update Form  -->
  <form name="form" method="POST" action="<c:url value='/community/update' />">
    <input type="hidden" name="commId" value="${community.id}" />
    <div class="omm-table-scroll"><table class="cTable">
      <tr>
        <th>커뮤니티 ID</th>
        <td>${community.id}</td>
      </tr>
      <tr>
        <th>이름</th>
        <td><input type="text" name="name" value="${community.name}"/></td>
      </tr>
      <tr>
        <th>설명</th>
        <td><input type="text" name="desc" value="${community.description}"/></td>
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
        <td>
          <select name="chairId">
            <option value="">없음</option>
            <c:forEach var="mem" items="${community.memberList}">
              <option value="${mem.userId}"
                <c:if test="${mem.userId eq community.chairId}">selected="selected"</c:if>>
                ${mem.userId}</option>
            </c:forEach>
          </select>
        </td>
      </tr>
      <tr>
        <th>회원</th>
        <td>
          <c:forEach var="mem" items="${community.memberList}">
            ${mem.userId} &nbsp;
          </c:forEach>
        </td>
      </tr>
    </table></div>
    <div class="buttons">
      <button type="button" onClick="commModify()">수정</button>
      <a class="btn" href="<c:url value='/community/list' />">커뮤니티 목록</a>
    </div>
  </form>

        </main>
        <c:set var="ommCurrentPage" value="community" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
