package com.scali.filesize.controller;

import com.scali.common.base.result.Result;
import com.scali.filesize.entity.SelectCondition;
import com.scali.filesize.entity.StorageInfo;
import com.scali.filesize.service.StorageInfoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 14:59 2023/12/28
 * @Description:
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/storage")
@Slf4j
public class StorageInfoController {
    private final StorageInfoService storageInfoService;
    @PostMapping("/info")
    public Result<List<StorageInfo>>  getStorageInfoService() {
        return Result.success(storageInfoService.getStorageInfoList());
    }

    @PostMapping("/summary")
    public Result<List<HashMap<String, Object>>> getStorageInfoSummary(@RequestBody @Validated Integer typeid) {
        return Result.success(storageInfoService.getSummaryStorage(typeid));
    }

    @PostMapping("/pig")
    public Result<HashMap<String, Object>> getSummaryPig() {
        return Result.success(storageInfoService.getSummaryPigInfo());
    }

    @PostMapping("/list")
    public Result<List<List<Object>>> getStorageList(@RequestBody @Validated Integer typeid) {
        return Result.success(storageInfoService.getStorageInfolist(typeid));
    }

    @PostMapping("/dash")
    public Result<List<List<Object>>> getDashstorageList() {
        return Result.success(storageInfoService.getdashList());
    }

    @PostMapping("/")
    public Result<List<Double>> getRateList() {
        return Result.success(storageInfoService.getStorageRatelist());
    }

}
