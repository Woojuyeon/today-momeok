package model.service;

public class FavoriteGroupCreationException extends Exception {
    private static final long serialVersionUID = 1L;

    public FavoriteGroupCreationException(String message) {
        super(message);
    }

    public FavoriteGroupCreationException(String message, Throwable cause) {
        super(message, cause);
    }
}
