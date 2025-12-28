package com.scali.filesize.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.redisson.misc.Hash;
import org.springframework.data.mongodb.core.aggregation.ArrayOperators;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 15:05 2024/6/1
 * @Description:
 */
@Mapper
public interface SystatusMapper {
    @Select("SELECT * from system_current_status")
    public HashMap<String, Integer> getSystemstatusinfo();
}
