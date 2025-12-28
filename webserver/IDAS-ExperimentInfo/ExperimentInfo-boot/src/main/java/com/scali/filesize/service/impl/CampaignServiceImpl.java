package com.scali.filesize.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.scali.filesize.entity.CampaignSignalInfo;
import com.scali.filesize.entity.DatabaseStatisticsInfo;
import com.scali.filesize.mapper.*;
import com.scali.filesize.repository.MetadataRepository;
import com.scali.filesize.service.CampaignService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 15:41 2023/4/20
 * @Description:
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class CampaignServiceImpl extends ServiceImpl<CampaignMapper, CampaignSignalInfo> implements CampaignService {
    private final SummaryMapper summaryMapper;
    private final AccessMapper accessMapper;
    private final StorageInfoMapper storageInfoMapper;
    private final CampaignshotinfoMapper campaignshotinfoMapper;
    private final DatabasestatisticsMapper databasestatisticsMapper;
    private final MetadataRepository metadataRepository;
    @Override
    public List<CampaignSignalInfo> getAllCampaign() {
        return this.baseMapper.getAllCampignList();
    }

    @Override
    public boolean updateCampInfoById(CampaignSignalInfo signalInfo) {
        return this.updateById(signalInfo);
    }

    @Override
    public CampaignSignalInfo getinfoByID(Integer id) {
        return this.baseMapper.selectById(id);
    }

    @Override
    public List<HashMap<String, Object>> getCampInfo() {
        return this.baseMapper.getCampInfo();
    }

    @Override
    public HashMap<String,Object> getAllInfo() {
        //        轮次id和info
        HashMap<String,Object> res = baseMapper.getMaxCamp();
        HashMap<String , Integer> storageDashinfo = databasestatisticsMapper.getstaticsStorageinfo();
        DatabaseStatisticsInfo databaseStatisticsInfo = databasestatisticsMapper.getstaticsDatabaseinfo();
        //        mds
        res.put("mds",databaseStatisticsInfo.getMdsStorageTotal());
//        self
        res.put("self",databaseStatisticsInfo.getSelfdaqStorageTotal());
//        activate shotnumber
        res.put("ac",databaseStatisticsInfo.getValidShotSum());
// 信号总数
        res.put("sig", databaseStatisticsInfo.getSignalRecordSum());

        res.put("udaonline",accessMapper.dashUdaAccess());
        res.put("mdsonline",accessMapper.dashmdsAccess());
        res.put("gateonline",accessMapper.dashGateAccess());
        res.put("usersum",accessMapper.getInuserSum()+accessMapper.getExuserSum());


        res.put("storagesum",storageDashinfo.get("storage_sum"));
        res.put("storageused",storageDashinfo.get("used"));
        res.put("storageavail",storageDashinfo.get("avail"));
        res.put("storagerate" , storageDashinfo.get("storage_rate"));
        return res;
    }

    @Override
    public List<List<Object>> getTimeLine() {
//        '2006~2011','2012~2017','2018~2023'
        List<HashMap<String, Object>> sixTo11 = baseMapper.getTimeLinelist("2006-01-01","2015-12-31");
//        List<HashMap<String, Object>> tweTo17 = baseMapper.getTimeLinelist("2012-01-01","2017-12-31");
        List<HashMap<String, Object>> eigthTo23 = baseMapper.getTimeLinelist("2016-01-01","2025-12-31");
        List<List<Object>> res = new ArrayList<>();
        for(HashMap<String, Object> camInfo : sixTo11){
            List<Object> midList = new ArrayList<>();
            midList.add(0);
//            顺序会乱
//            midList.addAll(camInfo.values());
            midList.add(camInfo.get("start"));
            midList.add(camInfo.get("end"));
            midList.add(camInfo.get("cam_id"));
            midList.add(camInfo.get("start_time"));
            midList.add(camInfo.get("end_time"));
            res.add(midList);
        }
        for(HashMap<String, Object> camInfo : eigthTo23){
            List<Object> midList = new ArrayList<>();
            midList.add(1);
            midList.add(camInfo.get("start"));
            midList.add(camInfo.get("end"));
            midList.add(camInfo.get("cam_id"));
            midList.add(camInfo.get("start_time"));
            midList.add(camInfo.get("end_time"));
            res.add(midList);
        }
        return res;
    }

    @Override
    public List<List<String>> getShotinfo() {
        List<HashMap<String, String>> shotinfo = campaignshotinfoMapper.getShotinfo();
        List<List<String>> result = new ArrayList<>();
        List<String> x = new ArrayList<>();
        List<String> y = new ArrayList<>();
        for (HashMap<String, String> info : shotinfo){
            x.add(info.get("dtime"));
            y.add(info.get("shotcount"));
        }
        result.add(x);
        result.add(y);
        return result;
    }
}
