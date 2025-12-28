package com.scali.filesize.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.scali.filesize.entity.StorageInfo;
import com.scali.filesize.mapper.DatabasestatisticsMapper;
import com.scali.filesize.mapper.StorageInfoMapper;
import com.scali.filesize.service.StorageInfoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.aggregation.ArrayOperators;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 14:57 2023/12/28
 * @Description:
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class StorageInfoServiceImpl extends ServiceImpl<StorageInfoMapper, StorageInfo> implements StorageInfoService {
    private final DatabasestatisticsMapper databasestatisticsMapper;
    @Override
    public List<StorageInfo> getStorageInfoList() {
        return baseMapper.getStorageList();
    }

    @Override
    public List<HashMap<String, Object>> getSummaryStorage(Integer typeid) {
        HashMap<String, Integer> mid;
        List<HashMap<String, Object>> res = new ArrayList<>();
        if(0 == typeid){
            mid = databasestatisticsMapper.getstaticsStorageinfo();
        }else{
            mid = baseMapper.getTypeListByid(typeid);
        }
        HashMap<String,Object> used = new HashMap<>();
        used.put("name","used");
        used.put("value",mid.get("used"));
        HashMap<String,Object> avail = new HashMap<>();
        avail.put("name","avail");
        avail.put("value",mid.get("avail"));
        res.add(used);
        res.add(avail);
        return res;
    }

    @Override
    public HashMap<String, Object> getSummaryPigInfo() {
        HashMap<String,Object> res = baseMapper.getStorageSum();
        HashMap<String,Object> mid = new HashMap<>();
        List<HashMap<String,Object>> storage =  baseMapper.getStorageTypeInfo();
        for (HashMap<String,Object> s : storage){
            mid.put((String) s.get("storage_type"),s.get("used_sum"));
        }
        res.put("piginfo",mid);
        return res;
    }

    @Override
    public List<List<Object>> getStorageInfolist(Integer typeid) {
        List<HashMap<String,Object>> storageinfo = baseMapper.getStorageTypeList(typeid);
        List<List<Object>> res = new ArrayList<>();
        List<Object> x = new ArrayList<>();
        List<Object> used = new ArrayList<>();
        List<Object> avil = new ArrayList<>();
        for(HashMap<String,Object> info : storageinfo){
            x.add(info.get("storage_name"));
            used.add(info.get("used_sum"));
            avil.add( info.get("avail_sum"));
        }
        res.add(x);
        res.add(used);
        res.add(avil);
        return res;
    }

    @Override
    public List<List<Object>> getdashList() {
        List<HashMap<String,Object>> dashstorageinfo = baseMapper.getDashlist();
        List<List<Object>> res = new ArrayList<>();
        List<Object> x = new ArrayList<>();
        List<Object> used = new ArrayList<>();
        List<Object> avil = new ArrayList<>();
        for(HashMap<String,Object> info : dashstorageinfo){
            x.add(info.get("storage_type"));
            used.add(info.get("used_sum"));
            avil.add( info.get("avail_sum"));
        }
        res.add(x);
        res.add(used);
        res.add(avil);
        return res;
    }

    @Override
    public List<Double> getStorageRatelist() {
        return baseMapper.getStorageRateInfo();
    }
}
