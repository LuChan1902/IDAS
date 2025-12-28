package com.scali.filesize.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.scali.filesize.entity.StorageInfo;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 14:55 2023/12/28
 * @Description:
 */

public interface StorageInfoService extends IService<StorageInfo> {
    List<StorageInfo> getStorageInfoList();

    List<HashMap<String, Object>> getSummaryStorage(Integer typeid);

    HashMap<String, Object> getSummaryPigInfo();

    List<List<Object>> getStorageInfolist(Integer typeid);
    List<List<Object>> getdashList();
    List<Double> getStorageRatelist();
}
