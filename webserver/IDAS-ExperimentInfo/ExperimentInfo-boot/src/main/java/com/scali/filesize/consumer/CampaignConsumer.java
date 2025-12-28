package com.scali.filesize.consumer;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.cache.Cache;
import com.scali.filesize.entity.CampaignShotinfo;
import com.scali.filesize.entity.CampaignSignalInfo;
import com.scali.filesize.entity.DatabaseStatisticsInfo;
import com.scali.filesize.mapper.*;
import com.scali.filesize.repository.MetadataRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * @Author:HE
 * @Date:Created in 10:35 2023/6/26
 * @Description:
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class CampaignConsumer {
    private final EastFileMetadataMapper eastFileMetadataMapper;
    private final CampaignMapper campaignMapper;
    private final CampaignshotinfoMapper campaignshotinfoMapper;
    private final SummaryMapper summaryMapper;
    private final MetadataRepository metadataRepository;

    private final DatabasestatisticsMapper databasestatisticsMapper;
    //设置一个groupid，避免消息被同group的其他consumer直接使用,campaign——signal_info
    @KafkaListener(topics = {"pulselist"},groupId = "CampignInfo")
    public void listen(ConsumerRecord<?, ?> record){
        Optional<?> kafkaMessage = Optional.ofNullable(record.value());
        if (kafkaMessage.isPresent()) {
            Object message = kafkaMessage.get();
//            System.out.println(new Date());
//          接收炮号：  124371
//            Date curTime = eastFileMetadataMapper.getShotNumTime((String) message);
            Date curTime = new Date();
            CampaignSignalInfo campignSignalInfo = campaignMapper.getUpdateCampInfo();
            campignSignalInfo.setEndShot(Integer.parseInt((String) message));
            campignSignalInfo.setEndTime(curTime);
            int shot_sum = campaignMapper.getDistinctShotNum(campignSignalInfo.getStartShot(),Integer.parseInt((String) message));
            campignSignalInfo.setCamShotSum(shot_sum);
            log.info("new shot sum is {}",shot_sum);
            campaignMapper.updateById(campignSignalInfo);
            campaignMapper.updateCampaignstatus();
        }
    }
//轮次shot信息，campaign_shotinfo
    @KafkaListener(topics = {"updatelist"},groupId = "CampignshotInfo")
    public void listenshotinfo(ConsumerRecord<?, ?> record){
        Optional<?> kafkaMessage = Optional.ofNullable(record.value());
        if (kafkaMessage.isPresent()) {
            Object message = kafkaMessage.get();
//          接收炮号：  124371
            Date curTime = eastFileMetadataMapper.getShotNumTime((String) message);
            // 创建日期格式化对象，指定日期格式
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String curtime = dateFormat.format(curTime);
            int shot_sum = eastFileMetadataMapper.getShotSuminfo(dateFormat.format(curTime));
            if (campaignshotinfoMapper.getShotId(curtime) == null){
                CampaignShotinfo campaignShotinfo = new CampaignShotinfo();
                campaignShotinfo.setDtime(curTime);
                campaignShotinfo.setShotcount(shot_sum);
                campaignshotinfoMapper.insert(campaignShotinfo);
            }else {
                CampaignShotinfo campaignShotinfo = new CampaignShotinfo();
                campaignShotinfo.setId(campaignshotinfoMapper.getShotId(curtime));
                campaignShotinfo.setDtime(curTime);
                campaignShotinfo.setShotcount(shot_sum);
                campaignshotinfoMapper.updateById(campaignShotinfo);
            }
            log.info("datetime: {},shotsum :{}",curtime,shot_sum);
        }
    }
//更新数据库信息概述表，database_statistics_info
    @KafkaListener(topics = {"updatelist"},groupId = "staticsinfo")
    public void updatestaticinfo(ConsumerRecord<?, ?> record){
        Optional<?> kafkaMessage = Optional.ofNullable(record.value());
        if (kafkaMessage.isPresent()) {
            int validshot = campaignMapper.getactivateShotSum();
            Long signalRecord = metadataRepository.getSignalSum().getSignalRecordSum();
            int mdsSumsize = (int) Math.round(summaryMapper.getSumFilesize());
            int selfSumsize = (int) Math.round(summaryMapper.getCamera1Filesize()+summaryMapper.getCamera2Filesize()+summaryMapper.getSelfDAQFilesize());
            Date curTime = new Date();
//            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
//            String curtime = dateFormat.format(curTime);
            DatabaseStatisticsInfo statisinfo = new DatabaseStatisticsInfo();
            statisinfo.setId(databasestatisticsMapper.getstaticsDatabaseinfo().getId());
            statisinfo.setMdsStorageTotal(mdsSumsize);
            statisinfo.setSelfdaqStorageTotal(selfSumsize);
            statisinfo.setSignalRecordSum(signalRecord);
            statisinfo.setValidShotSum(validshot);
            statisinfo.setCtime(curTime);
            databasestatisticsMapper.updateById(statisinfo);
            log.info("update database statisctics info");
            campaignMapper.updateStaticsinfostatus();
        }
    }
}
