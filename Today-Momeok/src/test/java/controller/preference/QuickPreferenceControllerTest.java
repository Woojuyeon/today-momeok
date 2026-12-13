package controller.preference;

import static org.junit.Assert.*;

import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.junit.Before;
import org.junit.Test;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.dao.PreferenceDAO;
import model.domain.Food;

public class QuickPreferenceControllerTest {
    private static final String URL = "jdbc:h2:mem:dao_tests;MODE=Oracle;DB_CLOSE_DELAY=-1";
    private final QuickPreferenceController controller = new QuickPreferenceController();
    private final PreferenceDAO preferences = new PreferenceDAO();
    private Map<String, Object> sessionValues;

    @Before
    public void setup() throws Exception {
        sql("DROP ALL OBJECTS",
                "CREATE TABLE users (user_id VARCHAR(10) PRIMARY KEY)",
                "CREATE TABLE food (food_id INTEGER PRIMARY KEY, food_name VARCHAR(100), food_category CHAR(3), "
                        + "food_calories INTEGER, food_image BLOB, food_image_ext VARCHAR(10), is_deleted INTEGER DEFAULT 0)",
                "CREATE TABLE like_food (user_id VARCHAR(10) REFERENCES users(user_id), food_id INTEGER REFERENCES food(food_id), "
                        + "like_created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, PRIMARY KEY(user_id, food_id))",
                "CREATE TABLE hate_food (user_id VARCHAR(10) REFERENCES users(user_id), food_id INTEGER REFERENCES food(food_id), "
                        + "hate_created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, PRIMARY KEY(user_id, food_id))",
                "INSERT INTO users VALUES ('alice'), ('bob')",
                "INSERT INTO food(food_id, food_name, food_category, food_calories, is_deleted) VALUES "
                        + "(1, 'Rice', 'KOR', 500, 0), (2, 'Soup', 'KOR', 300, 0), "
                        + "(3, 'Sushi', 'JPN', 400, 0), (4, 'Deleted', 'KOR', 200, 1)");
        sessionValues = session("alice");
    }

    @Test
    public void excludesBothPreferencesAndDeletedFoodAndKeepsCardOnRefresh() throws Exception {
        preferences.addLike("alice", 1);
        preferences.addHate("alice", 2);
        Web first = get();
        assertEquals(3, first.food().getFoodId());
        assertEquals(1, first.attributes.get("remainingCount"));
        Web refresh = get();
        assertEquals(3, refresh.food().getFoodId());
        assertEquals(first.attributes.get("token"), refresh.attributes.get("token"));
        Web otherUser = new Web("GET", session("bob"));
        otherUser.execute();
        assertEquals(3, otherUser.attributes.get("remainingCount"));
    }

    @Test
    public void likeUsesLoggedInUserAndRefreshOrDuplicateCannotSaveAgain() throws Exception {
        onlyRice();
        Web card = get();
        Web save = choice(card, "like").param("userId", "bob");
        assertEquals("redirect:/preference/quick", save.execute());
        assertEquals(List.of(1), preferences.findLikes("alice").stream().map(Food::getFoodId).toList());
        assertTrue(preferences.findLikes("bob").isEmpty());
        assertNull(get().food());
        Web duplicate = choice(card, "hate");
        duplicate.execute();
        assertEquals(409, duplicate.status);
        assertTrue(preferences.findHates("alice").isEmpty());
        assertEquals(1, preferences.findLikes("alice").size());
    }

    @Test
    public void hateAppearsInExistingHateListAndIsNoLongerOffered() throws Exception {
        onlyRice();
        assertEquals("redirect:/preference/quick", choice(get(), "hate").execute());
        assertEquals(1, preferences.findHates("alice").getFirst().getFoodId());
        assertTrue(preferences.findLikes("alice").isEmpty());
        assertNull(get().food());
    }

    @Test
    public void skipDoesNotSaveOrRepeatUntilExplicitRestart() throws Exception {
        Set<Integer> seen = new HashSet<>();
        Web card = get();
        for (int i = 0; i < 3; i++) {
            assertNotNull(card.food());
            assertTrue(seen.add(card.food().getFoodId()));
            assertEquals("redirect:/preference/quick", choice(card, "skip").execute());
            card = get();
        }
        assertNull(card.food());
        assertEquals(3, card.attributes.get("skippedCount"));
        assertTrue(preferences.findLikes("alice").isEmpty());
        assertTrue(preferences.findHates("alice").isEmpty());
        Web restart = new Web("POST", sessionValues).param("choice", "restart")
                .param("token", (String) card.attributes.get("token"));
        assertEquals("redirect:/preference/quick", restart.execute());
        assertNotNull(get().food());
    }

    @Test
    public void badTokenFoodIdAndChoiceDoNotWriteOrLoseCurrentCard() throws Exception {
        Web card = get();
        Web forgedToken = choice(card, "like").param("token", "invalid");
        forgedToken.execute();
        assertEquals(409, forgedToken.status);
        Web forgedId = choice(card, "like").param("foodId", "999");
        forgedId.execute();
        assertEquals(400, forgedId.status);
        Web badChoice = choice(card, "unknown");
        badChoice.execute();
        assertEquals(400, badChoice.status);
        Web multipleIds = choice(card, "like").param("foodId", "1", "2");
        multipleIds.execute();
        assertEquals(400, multipleIds.status);
        assertEquals(card.food().getFoodId(), get().food().getFoodId());
        assertTrue(preferences.findLikes("alice").isEmpty());
        assertTrue(preferences.findHates("alice").isEmpty());
    }

    @Test
    public void unauthenticatedAndUnsupportedRequestsAreRejected() {
        Web anonymous = new Web("GET", null);
        assertEquals("redirect:/login", anonymous.execute());
        Web put = new Web("PUT", sessionValues);
        put.execute();
        assertEquals(405, put.status);
        assertEquals("GET, POST", put.headers.get("Allow"));
    }

    @Test
    public void preferenceAddedElsewhereIsKeptAndNotOverwritten() throws Exception {
        onlyRice();
        Web card = get();
        preferences.addHate("alice", 1);
        assertEquals("redirect:/preference/quick", choice(card, "like").execute());
        assertTrue(preferences.findLikes("alice").isEmpty());
        assertEquals(1, preferences.findHates("alice").size());
        Web next = get();
        assertNull(next.food());
        assertTrue(next.attributes.get("noticeMessage").toString().contains("이미 등록"));
    }

    @Test
    public void foodDeletedAfterDisplayCannotBeSaved() throws Exception {
        onlyRice();
        Web card = get();
        sql("UPDATE food SET is_deleted=1 WHERE food_id=1");
        assertEquals("redirect:/preference/quick", choice(card, "like").execute());
        assertTrue(preferences.findLikes("alice").isEmpty());
        assertNull(get().food());
    }

    @Test
    public void failedSaveRollsBackAndKeepsCardAvailableForRetry() throws Exception {
        onlyRice();
        Web card = get();
        sql("ALTER TABLE like_food ADD CONSTRAINT reject_rice CHECK (food_id <> 1)");
        Web failed = choice(card, "like");
        assertEquals("/preference/quickPreference.jsp", failed.execute());
        assertEquals(503, failed.status);
        assertEquals(1, failed.food().getFoodId());
        assertEquals(card.attributes.get("token"), failed.attributes.get("token"));
        assertTrue(preferences.findLikes("alice").isEmpty());
        sql("ALTER TABLE like_food DROP CONSTRAINT reject_rice");
        assertEquals("redirect:/preference/quick", choice(failed, "like").execute());
        assertEquals(1, preferences.findLikes("alice").size());
    }

    @Test
    public void concurrentOppositeChoicesFromDifferentSessionsStoreOnlyOnePreference() throws Exception {
        onlyRice();
        Web first = get();
        Map<String, Object> otherSession = session("alice");
        Web second = new Web("GET", otherSession);
        second.execute();
        Web like = choice(first, "like");
        Web hate = new Web("POST", otherSession).param("choice", "hate").param("foodId", "1")
                .param("token", (String) second.attributes.get("token"));
        CountDownLatch start = new CountDownLatch(1);
        try (var executor = Executors.newFixedThreadPool(2)) {
            var one = executor.submit(() -> { start.await(); return like.execute(); });
            var two = executor.submit(() -> { start.await(); return hate.execute(); });
            start.countDown();
            assertEquals("redirect:/preference/quick", one.get(5, TimeUnit.SECONDS));
            assertEquals("redirect:/preference/quick", two.get(5, TimeUnit.SECONDS));
        }
        assertEquals(1, preferences.findLikes("alice").size() + preferences.findHates("alice").size());
    }

    @Test
    public void changingAccountInSameSessionResetsSkippedCards() throws Exception {
        onlyRice();
        choice(get(), "skip").execute();
        assertNull(get().food());
        sessionValues.put("userId", "bob");
        assertEquals(1, get().food().getFoodId());
    }

    @Test
    public void imageMimeTypesAreValidatedAndEmptyFoodListIsHandled() throws Exception {
        onlyRice();
        sql("UPDATE food SET food_image=X'010203', food_image_ext='JPEG' WHERE food_id=1");
        assertEquals("data:image/jpeg;base64,AQID", get().attributes.get("foodImageSource"));
        sql("UPDATE food SET food_image_ext='svg' WHERE food_id=1");
        assertNull(get().attributes.get("foodImageSource"));
        sql("UPDATE food SET is_deleted=1");
        Web empty = get();
        assertNull(empty.food());
        assertEquals(0, empty.attributes.get("remainingCount"));
    }

    @Test
    public void keepsEntryPageAfterChoosingFood() {
        for (String from : List.of("/main", "/user/menu", "/preference/like", "/preference/hate")) {
            Web card = new Web("GET", sessionValues).param("from", from);
            card.execute();
            assertEquals(from, card.attributes.get("quickBackPath"));
            Web skipped = choice(card, "skip").param("from", from);
            assertEquals("redirect:/preference/quick?from="
                    + java.net.URLEncoder.encode(from, java.nio.charset.StandardCharsets.UTF_8), skipped.execute());
            sessionValues = session("alice");
        }
    }

    @Test
    public void unknownOrMissingEntryPageFallsBackToHome() {
        for (String from : List.of("https://example.com", "//example.com", "/other", "")) {
            Web card = new Web("GET", sessionValues).param("from", from);
            card.execute();
            assertEquals("/main", card.attributes.get("quickBackPath"));
        }
        assertEquals("/main", get().attributes.get("quickBackPath"));
    }

    private Web get() {
        Web web = new Web("GET", sessionValues);
        assertEquals("/preference/quickPreference.jsp", web.execute());
        return web;
    }

    private Web choice(Web card, String choice) {
        return new Web("POST", sessionValues).param("choice", choice)
                .param("foodId", Integer.toString(card.food().getFoodId()))
                .param("token", (String) card.attributes.get("token"));
    }

    private void onlyRice() throws Exception {
        sql("UPDATE food SET is_deleted=1 WHERE food_id<>1");
    }

    private static Map<String, Object> session(String userId) {
        Map<String, Object> values = new HashMap<>();
        values.put("userId", userId);
        return values;
    }

    private static void sql(String... statements) throws Exception {
        try (Connection connection = DriverManager.getConnection(URL, "sa", "");
                Statement statement = connection.createStatement()) {
            for (String sql : statements) {
                statement.execute(sql);
            }
        }
    }

    private static Object defaultValue(Class<?> type) {
        if (!type.isPrimitive() || type == void.class) {
            return null;
        }
        return type == boolean.class ? false : 0;
    }

    private class Web {
        private final Map<String, String[]> parameters = new HashMap<>();
        private final Map<String, Object> attributes = new HashMap<>();
        private final Map<String, String> headers = new HashMap<>();
        private final HttpServletRequest request;
        private final HttpServletResponse response;
        private int status = 200;

        private Web(String method, Map<String, Object> values) {
            HttpSession session = values == null ? null : (HttpSession) Proxy.newProxyInstance(
                    getClass().getClassLoader(), new Class<?>[] { HttpSession.class }, (proxy, called, args) -> {
                        return switch (called.getName()) {
                            case "getAttribute" -> values.get(args[0]);
                            case "setAttribute" -> values.put((String) args[0], args[1]);
                            default -> defaultValue(called.getReturnType());
                        };
                    });
            request = (HttpServletRequest) Proxy.newProxyInstance(getClass().getClassLoader(),
                    new Class<?>[] { HttpServletRequest.class }, (proxy, called, args) -> {
                        return switch (called.getName()) {
                            case "getMethod" -> method;
                            case "getSession" -> session;
                            case "getParameter" -> parameters.containsKey(args[0]) ? parameters.get(args[0])[0] : null;
                            case "getParameterValues" -> parameters.get(args[0]);
                            case "setAttribute" -> attributes.put((String) args[0], args[1]);
                            case "getAttribute" -> attributes.get(args[0]);
                            default -> defaultValue(called.getReturnType());
                        };
                    });
            response = (HttpServletResponse) Proxy.newProxyInstance(getClass().getClassLoader(),
                    new Class<?>[] { HttpServletResponse.class }, (proxy, called, args) -> {
                        if (called.getName().equals("setStatus")) {
                            status = (int) args[0];
                        } else if (called.getName().equals("setHeader")) {
                            headers.put((String) args[0], (String) args[1]);
                        }
                        return defaultValue(called.getReturnType());
                    });
        }

        private Web param(String name, String... values) {
            parameters.put(name, values);
            return this;
        }

        private String execute() {
            return controller.execute(request, response);
        }

        private Food food() {
            return (Food) attributes.get("food");
        }
    }
}
