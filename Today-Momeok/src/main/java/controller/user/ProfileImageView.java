package controller.user;

import java.util.Base64;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.servlet.http.HttpServletRequest;
import model.domain.User;
import model.service.UserManager;
import model.service.ExistingUserException;

public final class ProfileImageView {
    private static final Logger LOGGER = LoggerFactory.getLogger(ProfileImageView.class);
    private ProfileImageView() {
    }

    public static void prepare(HttpServletRequest request, Collection<String> userIds) {
        List<String> uniqueIds = userIds.stream()
                .filter(Objects::nonNull)
                .filter(userId -> !userId.isBlank())
                .distinct()
                .toList();
        List<User> profiles = new ArrayList<>();
        for (String userId : uniqueIds) {
            try {
                User user = UserManager.getInstance().getUser(userId);
                if (user != null) {
                    profiles.add(user);
                }
            } catch (SQLException | ExistingUserException e) {
                LOGGER.warn("프로필 사진 조회 실패", e);
            }
        }
        request.setAttribute("profileImageSources", createSources(profiles));
    }

    public static Map<String, String> createSources(Collection<User> profiles) {
        Map<String, String> sources = new HashMap<>();
        for (User user : profiles) {
            byte[] image = user.getImage();
            String extension = user.getImageExt();
            if (image == null || image.length == 0 || extension == null) {
                continue;
            }
            String mimeType = switch (extension.toLowerCase(Locale.ROOT)) {
                case "jpg", "jpeg" -> "image/jpeg";
                case "png" -> "image/png";
                case "gif" -> "image/gif";
                case "bmp" -> "image/bmp";
                default -> null;
            };
            if (mimeType != null) {
                sources.put(user.getUserId(),
                        "data:" + mimeType + ";base64," + Base64.getEncoder().encodeToString(image));
            }
        }
        return sources;
    }
}
