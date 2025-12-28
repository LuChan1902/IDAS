package com.scali.filesize.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.redisson.misc.Hash;
import org.springframework.data.mongodb.core.aggregation.ArrayOperators;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 20:50 2023/4/11
 * @Description:在这个mapper下面取各个数据库的统计信息。shot_count;count;fsize_sum
 */
@Mapper
public interface SummaryMapper{
    @Select("SELECT ROUND(sum(ysize)/1024,2) From database_count_by_year where subtree = 0")
    public Double getSumFilesize();
    @Select("SELECT ROUND(sum(datasize),2) From database_selfdaq_sizeinfo where ctime = (SELECT MAX(ctime) FROM database_selfdaq_sizeinfo)")
    public Double getSelfDAQFilesize();
    @Select("SELECT ROUND(sum(datasize),2) From database_camera1_sizeinfo where ctime = (SELECT MAX(ctime) FROM database_camera1_sizeinfo)")
    public Double getCamera1Filesize();
    @Select("SELECT ROUND(sum(datasize),2) From database_camera2_sizeinfo where ctime = (SELECT MAX(ctime) FROM database_camera2_sizeinfo)")
    public Double getCamera2Filesize();
    @Select("SELECT format(sum(ysize)/1024,2) as size_sum ,sum(count) as f_count,sum(shot_count) as s_count From database_count_by_year where subtree = #{subId}")
    public HashMap<String,Object> getStaticByYear(@Param("subId") Integer subId);
    @Select("SELECT sum(count) From database_count_by_year WHERE subtree = #{subId}")
    public Integer getCountfile(@Param("subId") Integer subId);
    @Select("SELECT format(sum(msize)/1024,2) as size_sum ,sum(count) as f_count,sum(shot_count) as s_count From database_count_by_month where subtree = #{subId}")
    public HashMap<String,Object> getStaticByMonth(@Param("subId") Integer subId);

    @Select("SELECT format(sum(dsize)/1024,2) as size_sum ,sum(count) as f_count,sum(shot_count) as s_count From database_count_by_day")
    public HashMap<String,Object> getStaticByDay();

    @Select("SELECT format(sum(dsize)/1024,2) as size_sum ,sum(count) as f_count,sum(shot_count) as s_count From database_count_by_day_east")
    public HashMap<String,Object> getStaticByDayEast();

    @Select("SELECT format(sum(dsize)/1024,2) as size_sum ,sum(count) as f_count,sum(shot_count) as s_count From database_count_by_day_east1")
    public HashMap<String,Object> getStaticByDayEast1();

    @Select("SELECT format(sum(shot_size)/1024,2) as size_sum ,sum(count) as f_count,count(Distinct shot_num) as s_count From database_count_by_shot")
    public HashMap<String,Object> getStaticByShot();

    @Select("SELECT format(sum(shot_size)/1024,2) as size_sum ,sum(count) as f_count,count(Distinct shot_num) as s_count From database_count_by_shot_east")
    public HashMap<String,Object> getStaticByShotEast();

    @Select("SELECT format(sum(shot_size)/1024,2) as size_sum ,sum(count) as f_count,count(Distinct shot_num) as s_count From database_count_by_shot_east1")
    public HashMap<String,Object> getStaticByShotEast1();

    @Select("SELECT format(sum(camp_size)/1024,2) as size_sum ,sum(count) as f_count,sum(shot_count) as s_count From database_count_by_campaign")
    public HashMap<String,Object> getStaticByCamp();

    @Select("SELECT format(sum(camp_size)/1024,2) as size_sum ,sum(count) as f_count,sum(shot_count) as s_count From database_count_by_campaign_east")
    public HashMap<String,Object> getStaticByCampEast();

    @Select("SELECT format(sum(camp_size)/1024,2) as size_sum ,sum(count) as f_count,sum(shot_count) as s_count From database_count_by_campaign_east1")
    public HashMap<String,Object> getStaticByCampEast1();

    @Select("SELECT ROUND(sum(ysize)/1024, 2) as size_sum From database_count_by_year where subtree = #{subId}")
    public HashMap<String,Double> getPigInfo(@Param("subId") Integer subId);

    @Select("SELECT tree_name,tree_size From database_mds_treeinfo")
    public List<HashMap<String,Object>> getTreePiginfo();

    @Select("SELECT tree_size From database_mds_treeinfo WHERE tree_id = #{treeId}")
    public Integer getEastTotal(@Param("treeId") Integer treeid);

    @Select("SELECT tree_id,tree_name,tree_size,tree_desc,ctime From database_mds_treeinfo")
    public List<HashMap<String,String>> getTreeTableinfo();

}
