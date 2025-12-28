package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.CampaignShotinfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 15:40 2024/1/11
 * @Description:
 */
@Mapper
public interface CampaignshotinfoMapper extends BaseMapper<CampaignShotinfo> {
    @Select("SELECT dtime,shotcount FROM campaign_shotinfo")
    public List<HashMap<String,String>> getShotinfo();

    @Select("SELECT id FROM campaign_shotinfo WHERE dtime = #{dtime}")
    public Integer getShotId(@Param("dtime")String dtime);
}
