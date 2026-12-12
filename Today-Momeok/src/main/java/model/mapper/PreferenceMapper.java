package model.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import model.domain.Food;

public interface PreferenceMapper {
    List<Food> findLikes(@Param("userId") String userId);

    List<Food> findHates(@Param("userId") String userId);

    int addLike(@Param("userId") String userId, @Param("foodId") int foodId);

    int addHate(@Param("userId") String userId, @Param("foodId") int foodId);

    int deleteLike(@Param("userId") String userId, @Param("foodId") int foodId);

    int deleteHate(@Param("userId") String userId, @Param("foodId") int foodId);
}
