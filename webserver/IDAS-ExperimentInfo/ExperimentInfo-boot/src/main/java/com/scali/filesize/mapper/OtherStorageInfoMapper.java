package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.OtherSysStorageInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.kafka.common.protocol.types.Field;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 21:56 2023/6/27
 * @Description:
 */
@Mapper
public interface OtherStorageInfoMapper extends BaseMapper<OtherSysStorageInfo> {
    @Select("SELECT i.camera1_id as selfdaq_id,i.sys_name,i.sys_shotname,i.sys_net,i.sys_os,i.sys_ip,i.sys_agreement,i.sys_department,i.sys_leader_name,i.sys_leader_mail,i.sys_leader_mobile, ROUND(s.datasize, 4) as datasize,s.ctime " +
            "FROM database_camera1_info as i LEFT JOIN database_camera1_sizeinfo as s " +
            "ON i.camera1_id = s.camera1_id ORDER BY ctime DESC , i.camera1_id ASC limit 10")
    public List<OtherSysStorageInfo> getCamera1Info();

    @Select("SELECT i.camera2_id as selfdaq_id,i.sys_name,i.sys_shotname,i.sys_net,i.sys_os,i.sys_ip,i.sys_agreement,i.sys_department,i.sys_leader_name,i.sys_leader_mail,i.sys_leader_mobile,ROUND(s.datasize, 4) as datasize,s.ctime " +
    "FROM database_camera2_info as i LEFT JOIN database_camera2_sizeinfo as s " +
    "ON i.camera2_id = s.camera2_id ORDER BY ctime DESC, i.camera2_id ASC limit 3")
    public List<OtherSysStorageInfo> getCamera2Info();

    @Select("SELECT i.selfdaq_id,i.sys_name,i.sys_shotname,i.sys_net,i.sys_os,i.sys_ip,i.sys_agreement,i.sys_department,i.sys_leader_name,i.sys_leader_mail,i.sys_leader_mobile,ROUND(s.datasize, 4) as datasize,s.ctime " +
            "FROM database_selfdaq_info as i LEFT JOIN database_selfdaq_sizeinfo as s " +
            "ON i.selfdaq_id = s.selfdaq_id ORDER BY ctime DESC, i.selfdaq_id ASC limit 26")
    public List<OtherSysStorageInfo> getselfdaqInfo();


    @Select("SELECT SUM(datasize) as datasize,ctime from database_camera1_sizeinfo GROUP BY ctime")
    public List<HashMap<String, String>> getcamera1DayPoint();
    @Select("SELECT SUM(datasize) as datasize,ctime from database_camera2_sizeinfo GROUP BY ctime")
    public List<HashMap<String, String>> getcamera2DayPoint();
    @Select("SELECT SUM(datasize) as datasize,ctime from database_selfdaq_sizeinfo GROUP BY ctime")
    public List<HashMap<String, String>> getselfdaqDayPoint();


    @Select("SELECT datasize ,ctime from database_camera1_sizeinfo WHERE #{sysId} = camera1_id")
    public List<HashMap<String, String>> getcamera1DayPointById(@Param("sysId") Integer sysId);
    @Select("SELECT datasize,ctime from database_camera2_sizeinfo WHERE #{sysId} = camera2_id")
    public List<HashMap<String, String>> getcamera2DayPointById(@Param("sysId") Integer sysId);
    @Select("SELECT datasize,ctime from database_selfdaq_sizeinfo WHERE #{sysId} = selfdaq_id")
    public List<HashMap<String, String>> getselfdaqDayPointById(@Param("sysId") Integer sysId);

/*
* 没有subtreeid
* */
    @Select("SELECT SUM(datasize) as datasize,camp_id from database_camera1_campsizeinfo GROUP BY camp_id")
    public List<HashMap<String, String>> getcamera1CampPoint();
    @Select("SELECT SUM(datasize) as datasize,camp_id from database_camera2_campsizeinfo GROUP BY camp_id")
    public List<HashMap<String, String>> getcamera2CampPoint();
    @Select("SELECT SUM(datasize) as datasize,cam_id as camp_id from database_selfdaq_campsizeinfo GROUP BY cam_id")
    public List<HashMap<String, String>> getselfdaqCampPoint();
//有subtreeid
    @Select("SELECT datasize as datasize,camp_id from database_camera2_campsizeinfo WHERE #{sysId} = camera2_id")
    public List<HashMap<String, String>> getcamera2CampPointById(@Param("sysId") Integer sysId);
    @Select("SELECT datasize as datasize,cam_id from database_selfdaq_campsizeinfo WHERE #{sysId} = selfdaq_id")
    public List<HashMap<String, String>> getselfdaqCampPointById(@Param("sysId") Integer sysId);
    @Select("SELECT datasize as datasize,camp_id from database_camera1_campsizeinfo WHERE #{sysId} = camera1_id")
    public List<HashMap<String, String>> getcamera1CampPointById(@Param("sysId") Integer sysId);

    @Select("SELECT selfdaq_id as selfdaqIdx,sys_shotname as selfdaqName from database_selfdaq_info")
    public List<HashMap<Integer, String>> getSelfdaqlist();

    @Select("SELECT camera1_id as selfdaqIdx,sys_shotname as selfdaqName from database_camera1_info")
    public List<HashMap<Integer, String>> getCamera1list();

    @Select("SELECT camera2_id as selfdaqIdx,sys_shotname as selfdaqName from database_camera2_info")
    public List<HashMap<Integer, String>> getCamera2list();

    @Select("SELECT i.sys_shotname, ROUND(s.datasize, 4) as datasize " +
            "FROM database_camera1_info as i LEFT JOIN database_camera1_sizeinfo as s " +
            "ON i.camera1_id = s.camera1_id WHERE s.ctime = (SELECT MAX(ctime) FROM database_camera1_info)")
    public List<HashMap<String, Object>> getCamera1PigInfo();

    @Select("SELECT i.sys_shotname, ROUND(s.datasize, 4) as datasize " +
            "FROM database_camera2_info as i LEFT JOIN database_camera2_sizeinfo as s " +
            "ON i.camera2_id = s.camera2_id WHERE s.ctime = (SELECT MAX(ctime) FROM database_camera2_info)")
    public List<HashMap<String, Object>> getCamera2PigInfo();

    @Select("SELECT i.sys_shotname, ROUND(s.datasize, 4) as datasize " +
            "FROM database_selfdaq_info as i LEFT JOIN database_selfdaq_sizeinfo as s " +
            "ON i.selfdaq_id = s.selfdaq_id WHERE s.ctime = (SELECT MAX(ctime) FROM database_selfdaq_info)")
    public List<HashMap<String, Object>> getSelfdaqPigInfo();
}
