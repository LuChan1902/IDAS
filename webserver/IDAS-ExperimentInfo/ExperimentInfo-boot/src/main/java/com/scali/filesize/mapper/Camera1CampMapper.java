package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.DatabaseCamera1Campsizeinfo;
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
public interface Camera1CampMapper extends BaseMapper<DatabaseCamera1Campsizeinfo> {
    @Select("SELECT camera1_id,datasize FROM database_camera1_sizeinfo WHERE ctime = #{date}")
    public List<HashMap<String,Object>> getCamera1Info(@Param("date") String date);

    @Select("SELECT datasize FROM database_camera1_sizeinfo WHERE camera1_id = #{came_id} and ctime between #{start} and #{end} ")
    public Float getCamera1LastCampInfo(@Param("start") String start,@Param("end") String end,@Param("came_id") Integer camera1);

    @Select("SELECT cam_id,DATE_FORMAT(start_time, '%Y-%m-%d') as start_time, DATE_FORMAT(DATE_ADD(end_time, INTERVAL 1 DAY), '%Y-%m-%d') as end_time FROM campaign_signal_info order by cam_id DESC limit 2")
    public List<HashMap<String, String>> getTimeInfo();

    @Select("SELECT MAX(cam_id) FROM campaign_signal_info")
    public Integer getMaxCamId();

    @Select("SELECT COUNT(*) FROM database_camera1_campsizeinfo WHERE camp_id = #{camp} and camera1_id = #{came}")
    public Integer getCamera1Count(@Param("camp") Integer camp,@Param("came") Integer came);
}
