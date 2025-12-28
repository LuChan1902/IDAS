package com.scali.filesize.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 22:23 2023/4/24
 * @Description:
 */
@Mapper
public interface EastFileMetadataMapper {

    @Select("SELECT SUM(fsize)/1099511627776 From database_east_info;")
    public double getEastFilesize();

    @Select("SELECT SUM(fsize)/1099511627776 From database_east1_info;")
    public double getEastFilesize1();


    @Select("SELECT ftime FROM database_east_info WHERE shot = #{shotNum} limit 1")
    public Date getShotNumTime(@Param("shotNum") String shotnum);

    @Select("SELECT MAX(ftime) FROM database_east_info WHERE shot < #{shotNum} limit 1")
    public Date getLastShotNumTime(@Param("shotNum") String shotnum);

    @Select("SELECT COUNT(DISTINCT shot) as count FROM database_east_info WHERE ftime = #{ftime}")
    public Integer getShotSuminfo(@Param("ftime") String datetime);


}
