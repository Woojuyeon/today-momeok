package controller.group;

import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Group;

public class ConfirmGroupController implements Controller {
    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        if (request.getMethod().equals("GET")) {
            HttpSession session = request.getSession(false);
            if (session == null || !UserSessionUtils.hasLogined(session)) {
                return "redirect:/login";
            }
            Group group = (Group) session.getAttribute("group");
            if (group == null) {
                return "redirect:/group";
            }

            boolean filterFoodLog = "true".equals(request.getParameter("filterFoodLog"));
            String days = request.getParameter("filterDays");
            int filterDays;
            try {
                filterDays = days == null || days.isBlank() ? group.getFilterDays() : Integer.parseInt(days);
                if (filterDays < 0 || filterDays > 31 || (filterFoodLog && (days == null || days.isBlank()))) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                request.setAttribute("group", group);
                request.setAttribute("errorMessage", "제외 일수는 0일부터 31일 사이로 입력해 주세요.");
                return "/group/makegroup.jsp";
            }

            group.setFilterFoodLog(filterFoodLog);
            group.setFilterDays(filterDays);
            request.setAttribute("group", group);
            return "forward:/recommend/result";
        }

        return "redirect:/group";
    }
}
