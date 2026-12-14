package controller.favoriteGroup;

import java.util.List;

import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Group;
import model.service.FavoriteGroupLookupException;
import model.service.GroupManager;

public class FavoriteGroupListController implements Controller {
    private final GroupManager groupManager = new GroupManager();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {

        if (request.getMethod().equals("GET")) {
            HttpSession session = request.getSession(false);
            String userId = session == null ? null : UserSessionUtils.getLoginUserId(session);

            if (userId == null) {
                return "redirect:/login";
            }

            try {
                List<Group> favoriteGroupList = groupManager.findFavoriteGroups(userId);
                request.setAttribute("favoriteGroupList", favoriteGroupList);
            } catch (FavoriteGroupLookupException e) {
                request.setAttribute("lookupError", e.getMessage());
            }

            if (Boolean.TRUE.equals(request.getAttribute("showFavoriteGroupPage"))) {
                return "/favoritegroup/favoritegroup.jsp";
            }
            return "/favoritegroup/favoritegrouplist.jsp";
        }

        return "redirect:/favoritegroup";
    }
}