package com.scali.filesize.service.impl;

import com.scali.filesize.mapper.CampinfoMapper;
import com.scali.filesize.mapper.WebscopecampaigninfoMapper;
import com.scali.filesize.service.CampService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 12:09 2024/1/4
 * @Description:
 */
@Service
@RequiredArgsConstructor
public class CampServiceImpl implements CampService {
    private final CampinfoMapper campinfoMapper;
    private final WebscopecampaigninfoMapper webscopecampaigninfoMapper;
    @Override
    public List<List<String>> getCampPulseinfo() {
        List<HashMap<String, String>> shotPulse = campinfoMapper.getShotPulse();
        List<List<String>> result = new ArrayList<>();
        List<String> x = new ArrayList<>();
        List<String> y = new ArrayList<>();
        for (HashMap<String, String> info : shotPulse){
            x.add(info.get("treeshot"));
            y.add(info.get("shot_len"));
        }
        result.add(x);
        result.add(y);
        return result;
    }

    @Override
    public List<List<String>> getCampIpinfo() {
        List<HashMap<String, String>> shotPulse = campinfoMapper.getShotIP();
        List<List<String>> result = new ArrayList<>();
        List<String> x = new ArrayList<>();
        List<String> y = new ArrayList<>();
        for (HashMap<String, String> info : shotPulse){
            x.add(info.get("treeshot"));
            y.add(info.get("pcrl01"));
        }
        result.add(x);
        result.add(y);
        return result;
    }
    @Override
    public HashMap<String, Long> getSignalDashinfo() {
        HashMap<String, Long> res = new HashMap<>();
        List<HashMap<String,Object>> treePiginfo = webscopecampaigninfoMapper.getTreePiginfo();
        for(HashMap<String,Object>  treeinfo : treePiginfo){
            res.put((String) treeinfo.get("treename"), (Long) treeinfo.get("count"));
        }
        return res;
    }
}
