package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.DatabaseCountByDay;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 15:33 2023/4/27
 * @Description:
 */
@Mapper
public interface CountDayMapper  extends BaseMapper<DatabaseCountByDay> {

    @Select("select ftime as dtime,sum(fsize)/1073741824 as dsize,count(*) as count,count(DISTINCT shot) as shot_count from database_east_info group by ftime")
    public List<DatabaseCountByDay> getMetadataByDay();

    @Select("select sum(fsize)/1073741824 as dsize,count(*) as count,count(DISTINCT shot) as shot_count from database_east1_info where ftime=#{ftime}")
    public DatabaseCountByDay getMetadata1ByDay(@Param("ftime") String ftime);

    @Select("select dtime,dsize from database_count_by_day")
    public List<HashMap<String,String>> getpoint();

    @Select("select dtime from database_count_by_day")
    public List<String> getx();
}
