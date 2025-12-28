package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.DatabaseCountByDay;
import com.scali.filesize.entity.DatabaseCountByShot;
import com.scali.filesize.entity.DatabaseCountshotByselect;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.kafka.common.protocol.types.Field;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 22:20 2023/4/11
 * @Description:
 */
@Mapper
public interface CountShotMapper extends BaseMapper<DatabaseCountByShot> {
    @Select("SELECT * FROM database_count_by_shot")
    public List<DatabaseCountByShot> getCountShot();

    @Select("SELECT * FROM database_count_by_shot WHERE shot_num=#{shot}")
    public DatabaseCountByShot getCountShotByshot(@Param("shot") String shot);
//GB
    @Select("select shot as shotNum, sum(fsize)/1073741824 as shotSize, count(*) as count from database_east1_info group by shot")
    public List<DatabaseCountByShot> getMetadata1ByShot();

    @Select("select * from database_count_by_shot where shot_num=#{shot}")
    public DatabaseCountByShot getAllByshot(@Param("shot") int shot);
/*
* 遍历性能差,更新mapper接口,分别获取shot_num和shot_size列表
* */
    @Select("select shot_num,shot_size from database_count_by_shot")
    public List<DatabaseCountshotByselect> getpoint();
    /*
     * 分别获取shot_num和shot_size列表的mapper接口
     * */
    @Select("select shot_num from database_count_by_shot")
    public List<String> getCountshotnum();
    @Select("select shot_size from database_count_by_shot limit #{lenth}")
    public List<String> getCountshotsize(@Param("lenth") Integer lenth);
    @Select("select shot_num,shot_size from database_count_by_shot_east")
    public List<DatabaseCountshotByselect> geteastpoint();

    @Select("select shot_num from database_count_by_shot_east")
    public List<String> geteastCountshotnum();
    @Select("select shot_size from database_count_by_shot_east limit #{lenth}")
    public List<String> geteastCountshotsize(@Param("lenth") Integer lenth);
    @Select("select shot_num,shot_size from database_count_by_shot_east1")
    public List<DatabaseCountshotByselect> geteast1point();
    @Select("select shot_num from database_count_by_shot_east1")
    public List<String> geteast1Countshotnum();
    @Select("select shot_size from database_count_by_shot_east1 limit #{lenth}")
    public List<String> geteast1Countshotsize(@Param("lenth") Integer lenth);

    @Select("select COUNT(shot_num) from database_count_by_shot")
    public String getActivateShotSum();
}
