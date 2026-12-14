package model.service;

public class FavoriteGroupLookupException extends Exception {
    private static final long serialVersionUID = 1L;

    public FavoriteGroupLookupException(Throwable cause) {
        super("즐겨찾기 그룹을 불러오지 못했습니다. 잠시 후 다시 시도해 주세요.", cause);
    }
}
