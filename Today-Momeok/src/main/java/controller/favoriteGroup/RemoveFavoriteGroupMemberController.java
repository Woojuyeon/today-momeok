package controller.favoriteGroup;

import controller.Controller;
import controller.page.CreateFavoriteGroupPageController;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Group;
import model.service.GroupManager;

public class RemoveFavoriteGroupMemberController implements Controller {
    private final CreateFavoriteGroupPageController pageController = new CreateFavoriteGroupPageController();
    private final GroupManager groupManager = new GroupManager();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        HttpSession session = request.getSession(false);
        if (session == null || !UserSessionUtils.hasLogined(session)) {
            return "redirect:/login";
        }
        if (!"POST".equals(request.getMethod())) {
            return "redirect:/favoritegroup";
        }

        Group favoriteGroup = (Group) session.getAttribute("favoriteGroup");
        if (favoriteGroup == null) {
            return "redirect:/favoritegroup/create";
        }

        String memberId = request.getParameter("userId");
        String loginId = UserSessionUtils.getLoginUserId(session);
        if (memberId == null || memberId.isBlank()) {
            request.setAttribute("errorMessage", "삭제할 회원을 선택해 주세요.");
        } else if (!groupManager.removeMember(favoriteGroup, memberId, loginId)) {
            request.setAttribute("errorMessage", "본인이거나 그룹에 없는 회원은 삭제할 수 없습니다.");
        }
        return pageController.execute(request, response);
    }
}
