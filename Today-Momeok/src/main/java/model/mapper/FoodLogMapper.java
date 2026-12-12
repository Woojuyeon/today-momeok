package model.mapper;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import model.domain.FoodLog;

public interface FoodLogMapper {
    List<FoodLog> getFoodLog(@Param("userId") String userId);

    int createLog(@Param("userId") String userId, @Param("eatenDate") Date eatenDate,
            @Param("groupId") int groupId, @Param("foodId") int foodId);
}
