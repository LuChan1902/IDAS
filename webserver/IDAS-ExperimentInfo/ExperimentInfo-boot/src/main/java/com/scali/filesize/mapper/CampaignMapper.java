package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.CampaignSignalInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.apache.kafka.common.protocol.types.Field;

import java.math.BigInteger;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 15:39 2023/4/20
 * @Description:
 */
@Mapper
public interface CampaignMapper extends BaseMapper<CampaignSignalInfo> {
    @Select("SELECT * FROM campaign_signal_info")
    public List<CampaignSignalInfo> getAllCampignList();

    @Select("SELECT cam_id,start_shot,end_shot,cam_shot_sum FROM campaign_signal_info")
    public List<HashMap<String, Object>> getCampInfo();

    @Select("SELECT MAX(end_time) FROM campaign_signal_info")
    public Date getLastEndTime();

    @Select("SELECT c.cam_id as camId , s.sta_name as staName FROM campaign_signal_info as c left join campaign_status_info as s " +
            "on c.sta_id = s.sta_id ORDER BY c.id DESC limit 1")
    public HashMap<String,Object> getMaxCamp();

    @Select("SELECT * FROM  campaign_signal_info ORDER BY id DESC limit 1")
    public CampaignSignalInfo getUpdateCampInfo();



    @Select("SELECT Count(Distinct shot) FROM  database_east_info where shot between #{start} and #{end}")
    public Integer getDistinctShotNum(@Param("start") Integer start, @Param("end") Integer end);

    @Select("select COUNT(*) from database_count_by_shot")
    public Integer getactivateShotSum();

    @Select("select record_sum from signal_record_totalinfo ORDER BY id DESC limit 1")
    public BigInteger getsignalSum();

    @Select("select cam_id,TIMESTAMPDIFF(DAY,#{start},start_time) start,TIMESTAMPDIFF(DAY,#{start},end_time) end," +
            "start_time,end_time from campaign_signal_info WHERE start_time BETWEEN #{start} AND #{end}")
    public List<HashMap<String,Object>> getTimeLinelist(@Param("start")String start,@Param("end")String end);


    @Update("UPDATE system_current_status SET campdata=1 WHERE id = 2")
    public Integer updateCampaignstatus();
    @Update("UPDATE system_current_status SET update_staticsinfo=1 WHERE id = 2")
    public Integer updateStaticsinfostatus();
}
