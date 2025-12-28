package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.DatabaseCountByDayEast1;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 17:27 2023/5/10
 * @Description:
 */
@Mapper
public interface CountByDayEast1Mapper  extends BaseMapper<DatabaseCountByDayEast1> {

    @Select("select dtime from database_count_by_day_east1")
    public List<String> getDtimeList();

    @Select("select dtime,dsize from database_count_by_day_east1")
    public List<HashMap<String,String>> getpoint();


}
