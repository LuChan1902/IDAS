package com.scali.filesize.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.scali.filesize.entity.CampaignSignalInfo;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 15:40 2023/4/20
 * @Description:
 */
public interface CampaignService extends IService<CampaignSignalInfo> {
    public List<CampaignSignalInfo> getAllCampaign();

    public boolean updateCampInfoById(CampaignSignalInfo signalInfo);

    public CampaignSignalInfo getinfoByID(Integer id);

    public List<HashMap<String, Object>> getCampInfo();

/*
* 获取前端dashboard中的内容
* */
    public HashMap<String,Object> getAllInfo();

    public  List<List<Object>> getTimeLine();

    public  List<List<String>> getShotinfo();
}
