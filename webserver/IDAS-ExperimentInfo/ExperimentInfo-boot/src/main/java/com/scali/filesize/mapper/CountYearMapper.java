package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.DatabaseCountByYear;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 15:48 2023/4/27
 * @Description:
 */
@Mapper
public interface CountYearMapper extends BaseMapper<DatabaseCountByYear> {
    @Select("select date_format(ftime,'%Y') as ytime,sum(fsize)/1073741824 as ysize, count(*) as count,count(DISTINCT shot) as shot_count from database_east_info group by date_format(ftime,'%Y')")
    public List<DatabaseCountByYear> getMetadataByYear();

    @Select("select sum(fsize)/1073741824 as ysize,count(*) as count ,count(DISTINCT shot) as shot_count from database_east1_info where date_format(ftime,'%Y')=#{ftime}")
    public DatabaseCountByYear getMetadata1ByYear(@Param("ftime") String ftime);

    @Select("select subtree from database_count_by_year where ytime=#{date}")
    public List<String> getSubtree(@Param("date") String date);

    @Select("SELECT ytime,ysize FROM database_count_by_year where subtree=#{subId}")
    public List<HashMap<String, String>> getCampInfo(@Param("subId") Integer subId);
}
