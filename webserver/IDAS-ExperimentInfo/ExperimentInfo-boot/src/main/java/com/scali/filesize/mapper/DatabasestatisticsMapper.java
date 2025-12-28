package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.DatabaseStatisticsInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.HashMap;

/**
 * @Author:HE
 * @Date:Created in 22:36 2024/1/21
 * @Description:
 */
@Mapper
public interface DatabasestatisticsMapper extends BaseMapper<DatabaseStatisticsInfo> {
    @Select("SELECT * FROM database_statistics_info")
    public DatabaseStatisticsInfo getstaticsDatabaseinfo();

    @Select("SELECT storage_sum ,storage_used as used,storage_avail as avail,storage_rate FROM storage_statistics_info")
    public HashMap<String , Integer> getstaticsStorageinfo();
}
