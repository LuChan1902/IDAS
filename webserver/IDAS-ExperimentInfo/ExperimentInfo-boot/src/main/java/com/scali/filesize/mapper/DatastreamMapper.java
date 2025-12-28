package com.scali.filesize.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.kafka.common.protocol.types.Field;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 9:42 2023/7/12
 * @Description:
 */
@Mapper
public interface DatastreamMapper {
    @Select("SELECT  Distinct ctime FROM " +
            "(SELECT ctime FROM database_datastream_realtime WHERE shot_num = (SELECT MAX(shot_num) FROM database_datastream_realtime) " +
            "UNION ALL " +
            "SELECT ctime FROM database_datastream_realtime_east WHERE shot_num = (SELECT MAX(shot_num) FROM database_datastream_realtime_east) " +
            "UNION ALL " +
            "SELECT ctime FROM database_datastream_realtime_east1 WHERE shot_num = (SELECT MAX(shot_num) FROM database_datastream_realtime_east1)) " +
            "AS t ORDER BY ctime ASC")
    public List<String> getTimeData();
    @Select("SELECT ctime FROM database_datastream_realtime WHERE shot_num = (SELECT MAX(shot_num) FROM database_datastream_realtime) ORDER BY ctime ASC")
    public List<String> getSumTimeData();

    @Select("SELECT IFNULL(datastream,0) from database_datastream_realtime where ctime = #{ctime} limit 1")
    public String getSumdatastreamBytime(@Param("ctime") String ctime);

    @Select("SELECT IFNULL(datastream,0) from database_datastream_realtime_east where ctime = #{ctime}")
    public String getEastdatastreamBytime(@Param("ctime") String ctime);
    @Select("SELECT IFNULL(datastream,0) from database_datastream_realtime_east1 where ctime = #{ctime}")
    public String getEast1datastreamBytime(@Param("ctime") String ctime);

    @Select("SELECT ctime,datastream from database_datastream_realtime_east WHERE shot_num = (SELECT MAX(shot_num) from database_datastream_realtime_east)")
    public List<HashMap<String,String>> getEastDatastreamData();
/*
* offtime 数据流
* */
    @Select("SELECT shot_num,datastream from database_datastream_offline")
    public List<HashMap<String,String>> getOfflinestream();

    @Select("SELECT ROUND(datastream, 4) from database_east_datastream WHERE id = (SELECT MAX(id) FROM database_east_datastream)")
    public Float getEASTdatastream();
    @Select("SELECT ROUND(datastream, 4) from database_t1_datastream WHERE id = (SELECT MAX(id) FROM database_t1_datastream)")
    public Float getT1datastream();
    @Select("SELECT ROUND(datastream, 4) from database_t2_datastream WHERE id = (SELECT MAX(id) FROM database_t2_datastream)")
    public Float getT2datastream();
    @Select("SELECT ROUND(datastream, 4) from database_t3_datastream WHERE id = (SELECT MAX(id) FROM database_t3_datastream)")
    public Float getT3datastream();
    @Select("SELECT ROUND(datastream, 4) from database_t4_datastream WHERE id = (SELECT MAX(id) FROM database_t4_datastream)")
    public Float getT4datastream();
    @Select("SELECT ROUND(datastream, 4) from database_t5_datastream WHERE id = (SELECT MAX(id) FROM database_t5_datastream)")
    public Float getT5datastream();
    @Select("SELECT ROUND(datastream, 4) from database_t6_datastream WHERE id = (SELECT MAX(id) FROM database_t6_datastream)")
    public Float getT6datastream();
    @Select("SELECT ROUND(datastream, 4) from database_t7_datastream WHERE id = (SELECT MAX(id) FROM database_t7_datastream)")
    public Float getT7datastream();
    @Select("SELECT ROUND(datastream, 4) from database_t8_datastream WHERE id = (SELECT MAX(id) FROM database_t8_datastream)")
    public Float getT8datastream();
}
