package com.scali.filesize.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.scali.filesize.entity.DatabaseCountByCampaign;
import com.scali.filesize.entity.DatabaseCountByCampaignEast;
import com.scali.filesize.entity.DatabaseCountByCampaignEast1;
import com.scali.filesize.mapper.CountByCampEast1Mapper;
import com.scali.filesize.mapper.CountByCampEastMapper;
import com.scali.filesize.mapper.CountCampMapper;
import com.scali.filesize.mapper.CountShotMapper;
import com.scali.filesize.service.CampaignService;
import com.scali.filesize.service.CountCampService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 11:30 2023/5/10
 * @Description:
 */
@Service
@RequiredArgsConstructor
public class CountCampServiceImpl extends ServiceImpl<CountCampMapper, DatabaseCountByCampaign> implements CountCampService {
    private final CampaignService campignService;

    private final CountShotMapper countShotMapper;

    private final CountByCampEastMapper countByCampEastMapper;

    private final CountByCampEast1Mapper countByCampEast1Mapper;

    @Override
    public void insertCountByCamp() {
        List<HashMap<String, Object>> campInfoList = campignService.getCampInfo();
        for(HashMap<String, Object> camp:campInfoList){
            DatabaseCountByCampaign countByCampign = new DatabaseCountByCampaign();
            int count = this.count(new LambdaQueryWrapper<DatabaseCountByCampaign>().eq(DatabaseCountByCampaign::getCampId, camp.get("cam_id")));
            if(count == 0) {
                countByCampign.setCampId((Integer) camp.get("cam_id"));
                countByCampign.setShot_count((Integer) camp.get("cam_shot_sum"));
                HashMap<String,Object> getFromeast = this.baseMapper.getMetaFilesizeByCamp((Integer) camp.get("start_shot"),(Integer) camp.get("end_shot"));
                HashMap<String,Object> getFromeast1 = this.baseMapper.getMeta1FilesizeByCamp((Integer) camp.get("start_shot"),(Integer) camp.get("end_shot"));
                countByCampign.setCampSize((Double) getFromeast.get("size") +  (Double) getFromeast1.get("size"));
                countByCampign.setCount((Long) getFromeast.get("count") + (Long) getFromeast1.get("count"));
                this.save(countByCampign);
            }
        }
    }

    @Override
    public void insertEastCountByCamp() {
        List<HashMap<String, Object>> campInfoList = campignService.getCampInfo();
        for(HashMap<String, Object> camp:campInfoList){
            DatabaseCountByCampaignEast countByCampignEast = new DatabaseCountByCampaignEast();
            int count = countByCampEastMapper.selectCount(new LambdaQueryWrapper<DatabaseCountByCampaignEast>().eq(DatabaseCountByCampaignEast::getCampId, camp.get("cam_id")));
            System.out.println(count);
            if(count == 0) {
                countByCampignEast.setCampId((Integer) camp.get("cam_id"));
                countByCampignEast.setShot_count((Integer) camp.get("cam_shot_sum"));
                HashMap<String,Object> getFromeast = this.baseMapper.getMetaFilesizeByCamp((Integer) camp.get("start_shot"),(Integer) camp.get("end_shot"));
                countByCampignEast.setCampSize((Double) getFromeast.get("size"));
                countByCampignEast.setCount((Long) getFromeast.get("count"));
                this.countByCampEastMapper.insert(countByCampignEast);
            }
        }
    }

    @Override
    public void insertEast1CountByCamp() {
        List<HashMap<String, Object>> campInfoList = campignService.getCampInfo();
        for(HashMap<String, Object> camp:campInfoList){
            DatabaseCountByCampaignEast1 countByCampignEast1 = new DatabaseCountByCampaignEast1();
            int count = countByCampEast1Mapper.selectCount(new LambdaQueryWrapper<DatabaseCountByCampaignEast1>().eq(DatabaseCountByCampaignEast1::getCampId, camp.get("cam_id")));
            if(count == 0) {
                countByCampignEast1.setCampId((Integer) camp.get("cam_id"));
                countByCampignEast1.setShot_count((Integer) camp.get("cam_shot_sum"));
                HashMap<String,Object> getFromeast = this.baseMapper.getMeta1FilesizeByCamp((Integer) camp.get("start_shot"),(Integer) camp.get("end_shot"));
                countByCampignEast1.setCampSize((Double) getFromeast.get("size"));
                countByCampignEast1.setCount((Long) getFromeast.get("count"));
                countByCampEast1Mapper.insert(countByCampignEast1);
            }
        }

    }
}
