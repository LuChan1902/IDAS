package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.DatabaseCountByMonth;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 15:38 2023/4/27
 * @Description:
 */
@Mapper
public interface CountMonthMapper  extends BaseMapper<DatabaseCountByMonth> {
//GB
    @Select("select date_format(ftime,'%Y-%m') as mtime,sum(fsize)/1073741824 as msize, count(*) as count ,count(DISTINCT shot) as shot_count from database_east_info group by date_format(ftime,'%Y-%m');")
    public List<DatabaseCountByMonth> getMetadataByMonth();

    @Select("select sum(fsize)/1073741824 as msize,count(*) as count,count(DISTINCT shot) as shot_count from database_east1_info where date_format(ftime,'%Y-%m')=#{ftime}")
    public DatabaseCountByMonth getMetadata1ByDay(@Param("ftime") String ftime);

    @Select("SELECT mtime,msize FROM database_count_by_month where subtree=#{subId}")
    public List<HashMap<String, String>> getCampInfo(@Param("subId") Integer subId);
}
