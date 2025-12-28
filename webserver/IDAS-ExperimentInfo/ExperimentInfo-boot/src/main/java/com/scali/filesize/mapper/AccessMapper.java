package com.scali.filesize.mapper;

import com.scali.filesize.entity.CampaignSignalInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author:HE
 * @Date:Created in 22:52 2023/8/15
 * @Description:
 */
@Mapper
public interface AccessMapper {
//    udaweb accessinfo
    @Select("SELECT user_sum FROM access_uda_online")
    public Integer dashUdaAccess();

    @Select("SELECT user_sum FROM access_gate_online WHERE node_id = 18003")
    public Integer dashGateAccess();
    @Select("SELECT user_sum FROM access_mds_online WHERE node_id = 20412")
    public Integer dashmdsAccess();

    /*
    * 饼图数据
    * */
    @Select("SELECT dept,user_sum FROM access_user_internal")
    public List<HashMap<String, Object>> getInPig();

    @Select("SELECT dept_shotname,user_sum FROM access_user_externel")
    public List<HashMap<String, Object>> getExPig();

    @Select("SELECT SUM(user_sum) FROM access_user_externel")
    public Integer getExuserSum();

    @Select("SELECT SUM(user_sum) FROM access_user_internal")
    public Integer getInuserSum();
    @Select("SELECT user_sum as userSum , node_id as nodeId FROM access_gate_online WHERE node_id != 18003 ")
    public List<HashMap<String,Integer>> getGatePigInfo();

    @Select("SELECT user_sum as userSum , node_id as nodeId FROM access_cs_online WHERE node_id != 20540")
    public List<HashMap<String,Integer>> getCSPigInfo();
    @Select("SELECT user_sum as userSum , node_id as nodeId ,ctime FROM access_gate_online")
    public List<HashMap<String,Integer>> getGateInfo();

    @Select("SELECT user_sum as userSum , node_id as nodeId , ctime FROM access_cs_online")
    public List<HashMap<String,Integer>> getCSInfo();

    @Select("SELECT user_sum as userSum , node_id as nodeId , ctime FROM access_mds_online")
    public List<HashMap<String,Integer>> getMdsInfo();
}
