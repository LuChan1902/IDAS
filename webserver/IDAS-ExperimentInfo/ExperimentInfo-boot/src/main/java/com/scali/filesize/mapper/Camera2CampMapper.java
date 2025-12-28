package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.DatabaseCamera2Campsizeinfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 10:28 2023/6/29
 * @Description:
 */
@Mapper
public interface Camera2CampMapper extends BaseMapper<DatabaseCamera2Campsizeinfo> {
    @Select("SELECT camera2_id,datasize FROM database_camera2_sizeinfo WHERE ctime = #{date}")
    public List<HashMap<String,Object>> getCamera2Info(@Param("date") String date);

    @Select("SELECT datasize FROM database_camera2_sizeinfo WHERE camera2_id = #{came_id} and ctime between #{start} and #{end} ")
    public Float getCamera2LastCampInfo(@Param("start") String start,@Param("end") String end,@Param("came_id") Integer camera2);

    @Select("SELECT COUNT(*) FROM database_camera2_campsizeinfo WHERE camp_id = #{camp} and camera2_id = #{came}")
    public Integer getCamera2Count(@Param("camp") Integer camp,@Param("came") Integer came);
}
