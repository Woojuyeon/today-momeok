<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:choose>
    <c:when test="${empty favoriteGroupList}">
        <section class="omm-card omm-empty-state"><img src="<c:url value='/images/omm/rice-logo.svg' />" alt=""><h2>즐겨찾는 그룹이 없어요</h2><p>함께 먹는 사람들을 모아 메뉴를 추천받아 보세요.</p><a class="omm-button omm-button-outline" href="<c:url value='/group' />">함께 먹기</a></section>
    </c:when>
    <c:otherwise>
        <div class="omm-stack">
            <c:forEach var="group" items="${favoriteGroupList}" varStatus="groupStatus">
                <article class="omm-card omm-card-padded omm-stack">
                    <h2 class="omm-section-title">함께 먹는 그룹 <c:out value="${groupStatus.count}" /></h2>
                    <ul class="omm-chips">
                        <c:forEach var="member" items="${group.members}">
                            <li class="omm-member-chip">
                                <c:set var="ommAvatarUserId" value="${member.userId}" />
                                <c:set var="ommAvatarClass" value="omm-avatar-small" />
                                <%@ include file="/WEB-INF/common/avatar.jspf" %>
                                <span><c:out value="${empty member.userName ? member.userId : member.userName}" /></span>
                            </li>
                        </c:forEach>
                    </ul>
                    <div class="omm-actions"><button class="omm-button omm-button-outline omm-button-small" type="button" disabled>수정 준비 중</button><button class="omm-button omm-button-danger omm-button-small" type="button" disabled>삭제 준비 중</button></div>
                </article>
            </c:forEach>
        </div>
    </c:otherwise>
</c:choose>
