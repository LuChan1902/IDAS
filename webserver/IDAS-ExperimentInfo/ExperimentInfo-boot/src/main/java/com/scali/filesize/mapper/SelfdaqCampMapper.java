package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.DatabaseSelfdaqCampsizeinfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 10:29 2023/6/29
 * @Description:
 */
@Mapper
public interface SelfdaqCampMapper extends BaseMapper<DatabaseSelfdaqCampsizeinfo> {
    @Select("SELECT selfdaq_id,datasize FROM database_selfdaq_sizeinfo WHERE ctime = #{date}")
    public List<HashMap<String,Object>> getSelfDAQInfo(@Param("date") String date);

    @Select("SELECT datasize FROM database_selfdaq_sizeinfo WHERE selfdaq_id = #{daq_id} and ctime between #{start} and #{end} ")
    public Float getSelfDAQLastInfo(@Param("start") String start,@Param("end") String end,@Param("daq_id") Integer daq_id);

    @Select("SELECT COUNT(*) FROM database_selfdaq_campsizeinfo WHERE cam_id = #{camp} and selfdaq_id = #{daq}")
    public Integer getSelfDAQCount(@Param("camp") Integer camp,@Param("daq") Integer daq);
}
