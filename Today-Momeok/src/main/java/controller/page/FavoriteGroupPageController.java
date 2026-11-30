package controller.page;

import java.util.List;

import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.dto.GroupDTO;
import model.service.GroupManager;

public class FavoriteGroupPageController implements Controller {
    private final GroupManager groupManager = new GroupManager();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {

        if (!"GET".equals(request.getMethod())) {
            response.setHeader("Allow", "GET");
            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            return null;
        }

        HttpSession session = request.getSession(false);
        String userId = session == null ? null : UserSessionUtils.getLoginUserId(session);
        if (userId == null) {
            return "redirect:/login";
        }

        String path = request.getServletPath();

        // 그룹 즐겨찾기 목록 페이지
        if ("/favoriteGroup/list".equals(path)) {
            List<GroupDTO> favoriteGroups = groupManager.findFavoriteGroups(userId);

            request.setAttribute("favoriteGroups", favoriteGroups);

            return "/favoritegroup/favoritegroup.jsp";
        }

        // 그룹 즐겨찾기 생성 페이지
        if ("/favoriteGroup/create".equals(path)) {
            return "/favoritegroup/createfavoritegroup.jsp";
        }

        // 그룹 즐겨찾기 편집 페이지
        if ("/favoriteGroup/edit".equals(path)) {
            return "/favoritegroup/editfavoritegroup.jsp";
        }

        response.sendError(HttpServletResponse.SC_NOT_FOUND);
        return null;
    }
}