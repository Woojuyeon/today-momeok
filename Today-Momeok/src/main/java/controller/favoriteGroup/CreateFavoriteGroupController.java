package controller.favoriteGroup;

import controller.Controller;
import controller.page.CreateFavoriteGroupPageController;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Group;
import model.domain.User;
import model.service.GroupManager;

public class CreateFavoriteGroupController implements Controller {
    private final CreateFavoriteGroupPageController pageController = new CreateFavoriteGroupPageController();
    private final GroupManager groupManager = new GroupManager();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        HttpSession session = request.getSession(false);
        if (session == null || !UserSessionUtils.hasLogined(session)) {
            return "redirect:/login";
        }

        String userId = UserSessionUtils.getLoginUserId(session);
        if ("GET".equals(request.getMethod())) {
            User user = groupManager.findMemberById(userId);
            if (user == null) {
                return "redirect:/login";
            }

            Group favoriteGroup = groupManager.createGroup(userId, user.getUserName());
            session.setAttribute("favoriteGroup", favoriteGroup);
            return pageController.execute(request, response);
        }

        if (!"POST".equals(request.getMethod())) {
            return "redirect:/favoritegroup";
        }

        Group favoriteGroup = (Group) session.getAttribute("favoriteGroup");
        if (favoriteGroup == null) {
            return "redirect:/favoritegroup/create";
        }

        String errorMessage;
        if (favoriteGroup.getMembers().size() < 2) {
            errorMessage = "같이 먹을 사람을 한 명 이상 추가해 주세요.";
        } else if (groupManager.createFavoriteGroup(favoriteGroup, userId) != null) {
            session.removeAttribute("favoriteGroup");
            return "redirect:/favoritegroup";
        } else if (groupManager.isDuplicateFavoriteGroup(favoriteGroup, userId)) {
            errorMessage = "이미 있는 그룹입니다.";
        } else {
            errorMessage = "그룹을 만들 수 없습니다. 구성원을 확인해 주세요.";
        }

        request.setAttribute("errorMessage", errorMessage);
        return pageController.execute(request, response);
    }
}
