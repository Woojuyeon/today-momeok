package controller.preference;

import java.io.Serializable;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import controller.Controller;
import controller.user.UserSessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.domain.Food;
import model.service.FoodManager;
import model.service.PreferenceManager;

public class QuickPreferenceController implements Controller {
    private static final Logger LOGGER = LoggerFactory.getLogger(QuickPreferenceController.class);
    private static final String SESSION_KEY = "quickPreference";
    private static final String VIEW = "/preference/quickPreference.jsp";
    private static final String REDIRECT = "redirect:/preference/quick";
    private static final Object SAVE_LOCK = new Object();
    private static final Set<String> BACK_PATHS = Set.of("/main", "/user/menu", "/preference/like", "/preference/hate");
    private final PreferenceManager preferences = PreferenceManager.getInstance();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        HttpSession session = request.getSession(false);
        String userId = session == null ? null : UserSessionUtils.getLoginUserId(session);
        if (userId == null) {
            return "redirect:/login";
        }
        String from = request.getParameter("from");
        boolean hasBackPath = from != null && BACK_PATHS.contains(from);
        request.setAttribute("quickBackPath", hasBackPath ? from : "/main");
        if (!"GET".equals(request.getMethod()) && !"POST".equals(request.getMethod())) {
            response.setHeader("Allow", "GET, POST");
            response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            request.setAttribute("errorMessage", "허용되지 않는 요청 방식입니다.");
            request.setAttribute("loadFailed", true);
            return VIEW;
        }

        // 같은 세션에서 중복 제출되더라도 한 카드의 선택은 한 번만 처리한다.
        synchronized (session) {
            QuickPreferenceState state = (QuickPreferenceState) session.getAttribute(SESSION_KEY);
            if (state == null || !state.userId.equals(userId)) {
                state = new QuickPreferenceState(userId);
                session.setAttribute(SESSION_KEY, state);
            }
            if ("POST".equals(request.getMethod())) {
                String view = choose(request, response, state);
                return REDIRECT.equals(view) && hasBackPath
                        ? REDIRECT + "?from=" + URLEncoder.encode(from, StandardCharsets.UTF_8)
                        : view;
            }
            if (state.notice != null) {
                request.setAttribute("noticeMessage", state.notice);
                state.notice = null;
            }
            return showCard(request, response, state);
        }
    }

    private String choose(HttpServletRequest request, HttpServletResponse response, QuickPreferenceState state) {
        if (!state.token.equals(request.getParameter("token"))) {
            response.setStatus(HttpServletResponse.SC_CONFLICT);
            request.setAttribute("errorMessage", "이미 처리되었거나 이전에 열린 카드입니다. 현재 음식을 확인하고 다시 선택해 주세요.");
            return showCard(request, response, state);
        }
        String choice = request.getParameter("choice");
        if ("restart".equals(choice)) {
            state.skipped.clear();
            state.clearCard();
            state.notice = "건너뛴 음식을 다시 보여드릴게요.";
            return REDIRECT;
        }
        if (!Set.of("like", "hate", "skip").contains(choice == null ? "" : choice)) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.setAttribute("errorMessage", "좋아요, 싫어요, 건너뛰기 중 하나를 선택해 주세요.");
            return showCard(request, response, state);
        }
        int foodId;
        try {
            String[] values = request.getParameterValues("foodId");
            if (values == null || values.length != 1) {
                throw new NumberFormatException();
            }
            foodId = Integer.parseInt(values[0]);
            if (foodId <= 0 || foodId != state.foodId) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.setAttribute("errorMessage", "현재 표시된 음식을 다시 확인해 주세요.");
            return showCard(request, response, state);
        }
        if ("skip".equals(choice)) {
            state.skipped.add(foodId);
            state.notice = "저장하지 않고 건너뛰었어요.";
        } else {
            try {
                boolean added = savePreference(state.userId, foodId, "like".equals(choice));
                state.notice = added
                        ? ("like".equals(choice) ? "좋아하는 음식에 저장했어요." : "싫어하는 음식에 저장했어요.")
                        : "이미 등록되었거나 삭제된 음식입니다. 다음 음식으로 넘어갑니다.";
            } catch (Exception e) {
                LOGGER.warn("간편 선호도 저장 실패", e);
                response.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
                request.setAttribute("errorMessage", "저장하지 못했어요. 잠시 후 다시 선택해 주세요.");
                return showCard(request, response, state);
            }
        }
        state.clearCard();
        return REDIRECT;
    }

    private String showCard(HttpServletRequest request, HttpServletResponse response, QuickPreferenceState state) {
        request.setAttribute("token", state.token);
        try {
            List<Food> unrated = findUnratedFoods(state.userId);
            state.skipped.retainAll(unrated.stream().map(Food::getFoodId).toList());
            List<Food> candidates = unrated.stream()
                    .filter(food -> !state.skipped.contains(food.getFoodId())).toList();
            Food food = candidates.stream().filter(candidate -> candidate.getFoodId() == state.foodId)
                    .findFirst().orElse(null);
            if (food == null && !candidates.isEmpty()) {
                food = candidates.get(ThreadLocalRandom.current().nextInt(candidates.size()));
                state.foodId = food.getFoodId();
                state.token = UUID.randomUUID().toString();
            }
            if (food == null && state.foodId != 0) {
                state.clearCard();
            }
            request.setAttribute("token", state.token);
            request.setAttribute("food", food);
            request.setAttribute("remainingCount", unrated.size());
            request.setAttribute("skippedCount", state.skipped.size());
            if (food != null) {
                prepareFoodImage(request, food);
                request.setAttribute("categoryName", switch (food.getFoodCategory()) {
                    case "KOR" -> "한식";
                    case "CHN" -> "중식";
                    case "JPN" -> "일식";
                    case "WES" -> "양식";
                    case "ASN" -> "아시아";
                    default -> "기타";
                });
            }
        } catch (IllegalStateException e) {
            LOGGER.warn("간편 선호도 목록 조회 실패", e);
            response.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            request.setAttribute("loadFailed", true);
            request.setAttribute("errorMessage", "음식 목록을 불러오지 못했어요. 잠시 후 다시 시도해 주세요.");
        }
        return VIEW;
    }

    private List<Food> findUnratedFoods(String userId) {
        Set<Integer> registered = new HashSet<>();
        Stream.concat(preferences.getLikeFood(userId).stream(), preferences.getHateFood(userId).stream())
                .forEach(food -> registered.add(food.getFoodId()));
        return FoodManager.getInstance().searchFoods(null, null).stream()
                .filter(food -> !registered.contains(food.getFoodId())).toList();
    }

    private boolean savePreference(String userId, int foodId, boolean like) throws Exception {
        // 한 서버 안의 간편 선호도 요청은 확인과 저장을 순서대로 처리한다.
        synchronized (SAVE_LOCK) {
            boolean registered = Stream.concat(preferences.getLikeFood(userId).stream(),
                    preferences.getHateFood(userId).stream()).anyMatch(food -> food.getFoodId() == foodId);
            if (registered || FoodManager.getInstance().findFoodById(foodId) == null) {
                return false;
            }
            return like ? preferences.addLikeFood(userId, foodId) : preferences.addHateFood(userId, foodId);
        }
    }

    private void prepareFoodImage(HttpServletRequest request, Food food) {
        if (food.getFoodImage() == null || food.getFoodImage().length == 0 || food.getFoodImageExt() == null) {
            return;
        }
        String extension = food.getFoodImageExt().toLowerCase(Locale.ROOT);
        String type = switch (extension) {
            case "jpg", "jpeg" -> "jpeg";
            case "png", "gif", "bmp" -> extension;
            default -> null;
        };
        if (type != null) {
            request.setAttribute("foodImageSource", "data:image/" + type + ";base64,"
                    + Base64.getEncoder().encodeToString(food.getFoodImage()));
        }
    }

    private static final class QuickPreferenceState implements Serializable {
        private static final long serialVersionUID = 1L;
        private final String userId;
        private final Set<Integer> skipped = new HashSet<>();
        private int foodId;
        private String token = UUID.randomUUID().toString();
        private String notice;

        private QuickPreferenceState(String userId) {
            this.userId = userId;
        }

        private void clearCard() {
            foodId = 0;
            token = UUID.randomUUID().toString();
        }
    }
}
