package controller.favoriteGroup;

import java.util.List;

import controller.Controller;
import controller.page.CreateFavoriteGroupPageController;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Group;
import model.domain.User;
import model.service.GroupManager;

public class AddFavoriteGroupMemberController implements Controller {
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

        String userName = request.getParameter("userName");
        if (userName == null || userName.isBlank()) {
            request.setAttribute("errorMessage", "검색할 이름을 입력해 주세요.");
            return pageController.execute(request, response);
        }

        userName = userName.strip();
        request.setAttribute("searchName", userName);
        List<User> results = groupManager.findMembersByName(userName);
        if (results == null) {
            request.setAttribute("errorMessage", "회원 조회에 실패했습니다. 다시 시도해 주세요.");
        } else if (results.isEmpty()) {
            request.setAttribute("NotFoundUser", true);
            request.setAttribute("errorMessage", "이름이 일치하는 회원이 없습니다.");
        } else {
            request.setAttribute("searchResults", results);
            String userId = request.getParameter("userId");
            // 검색 요청에는 userId가 없고, 추가 버튼을 누른 경우에만 전달된다.
            if (userId != null) {
                User selected = results.stream()
                        .filter(member -> userId.equals(member.getUserId()))
                        .findFirst().orElse(null);
                if (selected == null) {
                    request.setAttribute("errorMessage", "검색 결과에서 회원을 선택해 주세요.");
                } else if (!groupManager.addMember(favoriteGroup, selected)) {
                    request.setAttribute("errorMessage", "이미 추가된 사용자입니다.");
                }
            }
        }
        return pageController.execute(request, response);
    }
}
