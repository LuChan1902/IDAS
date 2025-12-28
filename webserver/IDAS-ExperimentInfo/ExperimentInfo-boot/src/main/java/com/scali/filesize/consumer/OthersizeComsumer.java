package com.scali.filesize.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.scali.filesize.entity.DatabaseCamera1Campsizeinfo;
import com.scali.filesize.entity.DatabaseCamera2Campsizeinfo;
import com.scali.filesize.entity.DatabaseSelfdaqCampsizeinfo;
import com.scali.filesize.mapper.Camera1CampMapper;
import com.scali.filesize.mapper.Camera2CampMapper;
import com.scali.filesize.mapper.SelfdaqCampMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.*;

/**
 * @Author:HE
 * @Date:Created in 10:17 2023/6/29
 * @Description:相机和自采系统轮次数据更新consumer
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class OthersizeComsumer {

    private final Camera1CampMapper camera1CampMapper;
    private final Camera2CampMapper camera2CampMapper;
    private final SelfdaqCampMapper selfdaqCampMapper;

    @KafkaListener(topics = {"camplist"},groupId = "campOthersize")
    public void listen(ConsumerRecord<?, ?> record) throws JsonProcessingException {
        Optional<?> kafkaMessage = Optional.ofNullable(record.value());
        if (kafkaMessage.isPresent()) {
            Object message = kafkaMessage.get();
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> map = mapper.readValue(message.toString(), new TypeReference<Map<String, Object>>(){});
            String date = (String) map.get("ctime");
            if(Objects.equals(record.key(), "1")){
                List<HashMap<String, Object>> newInfo = camera1CampMapper.getCamera1Info(date);
                List<HashMap<String, String>> timeInfo = camera1CampMapper.getTimeInfo();
//                当前最新轮次id
                Integer camp_id = camera1CampMapper.getMaxCamId();
                String last_endTime = timeInfo.get(1).get("end_time");
                String cur_startTime = timeInfo.get(0).get("start_time");

////[{datasize=43.0, camera1_id=4}, {datasize=20.0, camera1_id=5}, {datasize=85.0, camera1_id=9}, {datasize=35.0, camera1_id=10}, {datasize=56.0, camera1_id=8},
//// {datasize=74.0, camera1_id=1}, {datasize=31.0, camera1_id=3}, {datasize=34.0, camera1_id=2}, {datasize=25.0, camera1_id=6}, {datasize=63.0, camera1_id=7}]
//                查找上一轮结束时间到这一轮开始时间之间的数据记录作为上一轮最后一次的采集数据【作为被减数】
                for(HashMap<String, Object> newinfo : newInfo){
                    Integer came_id = (Integer) newinfo.get("camera1_id");
                    Float datasize = (Float)newinfo.get("datasize") - camera1CampMapper.getCamera1LastCampInfo(last_endTime, cur_startTime,came_id) ;
                    Integer count = camera1CampMapper.getCamera1Count(camp_id,came_id);
                    if(0 == count){
//                        insert
                        DatabaseCamera1Campsizeinfo camera1Campsizeinfo = new DatabaseCamera1Campsizeinfo();
                        camera1Campsizeinfo.setCampId(camp_id);
                        camera1Campsizeinfo.setDatasize(datasize);
                        camera1Campsizeinfo.setCamera1Id(came_id);
                        camera1CampMapper.insert(camera1Campsizeinfo);
                        log.info("insert camera1 {} data",came_id);
                    }else{
//                        update
                        Map<String, Object> param = new HashMap<>();
                        param.put("camp_id", camp_id);
                        param.put("camera1_id", came_id);
                        List<DatabaseCamera1Campsizeinfo> camera1Campsizeinfolist = camera1CampMapper.selectByMap(param);
                        for (DatabaseCamera1Campsizeinfo c1 : camera1Campsizeinfolist){
                            c1.setDatasize(datasize);
                            camera1CampMapper.updateById(c1);
                            log.info("update camera1 {} data",came_id);
                        }
                    }
                }
            }else if (Objects.equals(record.key(),"2")) {
////                camera2轮次信息处理
                List<HashMap<String, Object>> newInfo = camera2CampMapper.getCamera2Info(date);
//                下面两个模块通用，后续可以提取处理，目前放在camera1mapper
                List<HashMap<String, String>> timeInfo = camera1CampMapper.getTimeInfo();
                Integer camp_id = camera1CampMapper.getMaxCamId();
                String end_time = timeInfo.get(0).get("start_time");
                String start_time = timeInfo.get(1).get("end_time");

                for(HashMap<String, Object> newinfo : newInfo){
                    Integer came_id = (Integer) newinfo.get("camera2_id");
                    Float datasize = (Float)newinfo.get("datasize") - camera2CampMapper.getCamera2LastCampInfo(start_time,end_time,came_id);
                    Integer count = camera2CampMapper.getCamera2Count(camp_id,came_id);
                    if(0 == count){
//                        insert
                        DatabaseCamera2Campsizeinfo camera2Campsizeinfo = new DatabaseCamera2Campsizeinfo();
                        camera2Campsizeinfo.setCampId(camp_id);
                        camera2Campsizeinfo.setDatasize(datasize);
                        camera2Campsizeinfo.setCamera2Id(came_id);
                        camera2CampMapper.insert(camera2Campsizeinfo);
                        log.info("insert camera2 {} data",came_id);
                    }else{
//                        update
                        Map<String, Object> param = new HashMap<>();
                        param.put("camp_id", camp_id);
                        param.put("camera2_id", came_id);
                        List<DatabaseCamera2Campsizeinfo> camera2Campsizeinfolist = camera2CampMapper.selectByMap(param);
                        for (DatabaseCamera2Campsizeinfo c2 : camera2Campsizeinfolist){
                            log.info("camera2 old info");
                            c2.setDatasize(datasize);
                            log.info("camera2 new info");
                            camera2CampMapper.updateById(c2);
                            log.info("update camera2 {} data",came_id);
                        }
                    }
                }
            } else if (Objects.equals(record.key(),"3")) {
////                自采信息处理
                List<HashMap<String, Object>> newInfo = selfdaqCampMapper.getSelfDAQInfo(date);
//                下面两个模块通用，后续可以提取处理，目前放在camera1mapper
                List<HashMap<String, String>> timeInfo = camera1CampMapper.getTimeInfo();
                Integer camp_id = camera1CampMapper.getMaxCamId();
                String end_time = timeInfo.get(0).get("start_time");
                String start_time = timeInfo.get(1).get("end_time");

                for(HashMap<String, Object> newinfo : newInfo){
                    Integer daq_id = (Integer) newinfo.get("selfdaq_id");
                    Float datasize = (Float)newinfo.get("datasize") - selfdaqCampMapper.getSelfDAQLastInfo(start_time,end_time,daq_id);
                    Integer count = selfdaqCampMapper.getSelfDAQCount(camp_id,daq_id);
                    if(0 == count){
//                        insert
                        DatabaseSelfdaqCampsizeinfo selfdaqCampsizeinfo = new DatabaseSelfdaqCampsizeinfo();
                        selfdaqCampsizeinfo.setCamId(camp_id);
                        selfdaqCampsizeinfo.setDatasize(datasize);
                        selfdaqCampsizeinfo.setSelfdaqId(daq_id);
                        selfdaqCampMapper.insert(selfdaqCampsizeinfo);
                        log.info("insert selfdaq {} data",daq_id);
                    }else{
//                        update
                        Map<String, Object> param = new HashMap<>();
                        param.put("cam_id", camp_id);
                        param.put("selfdaq_id", daq_id);
                        List<DatabaseSelfdaqCampsizeinfo> selfCampsizeinfolist = selfdaqCampMapper.selectByMap(param);
                        for (DatabaseSelfdaqCampsizeinfo c3 : selfCampsizeinfolist){
                            log.info("selfdaq old info");
                            c3.setDatasize(datasize);
                            log.info("selfdaq new info");
                            selfdaqCampMapper.updateById(c3);
                            log.info("update selfdaq {} data",daq_id);
                        }
                    }
                }
            }
            else {
                log.info("Collection Selfdaq system send msg error");
            }
        }
    }
}
