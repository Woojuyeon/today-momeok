<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>오늘 뭐 먹지 | 커뮤니티</title>
    <%@ include file="/WEB-INF/common/head.jspf" %>

</head>
<body class="omm">
    <a class="omm-skip-link" href="#main-content">본문 바로가기</a>
    <div class="omm-app">
        <c:set var="ommPageTitle" value="커뮤니티" />
        <c:set var="ommBackPath" value="/main" />
        <%@ include file="/WEB-INF/common/page-header.jspf" %>
        <main id="main-content" class="omm-main omm-stack-lg omm-legacy">


  <div class="title">
    <span>커뮤니티 관리 - 리스트</span>
  </div>
  <div class="omm-table-scroll"><table class="cTable">
    <tr>
      <!-- <td>커뮤니티 ID</td> -->
      <th>이름</th>
      <th>설명</th>
      <th>회원수</th>
    </tr>
    <c:forEach var="comm" items="${commList}">
      <tr>
        <td><a href="<c:url value='/community/view'>
                        <c:param name='commId' value='${comm.id}'/>
                     </c:url>">
            ${comm.name}</a></td>
        <td>${comm.description}</td>
        <td>${comm.numOfMembers}</td>
      </tr>
    </c:forEach>
  </table></div>
  <div class="buttons">
    <a class="btn" href="<c:url value='/community/create'/>">커뮤니티 추가</a>
    <a class="btn" href="<c:url value='/user/list'/>">사용자 목록</a>
  </div>

        </main>
        <c:set var="ommCurrentPage" value="community" />
        <%@ include file="/WEB-INF/common/bottom-nav.jspf" %>
    </div>
</body>
</html>
