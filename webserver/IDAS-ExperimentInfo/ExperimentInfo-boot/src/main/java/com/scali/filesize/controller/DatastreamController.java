package com.scali.filesize.controller;

import com.scali.common.base.result.Result;
import com.scali.filesize.service.DatastreamService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 9:38 2023/7/12
 * @Description:
 */
@RestController
@Slf4j
@RequestMapping("/datastream")
@RequiredArgsConstructor
public class DatastreamController {
    private final DatastreamService datastreamService;
    @RequestMapping("/all")
    public Result<List<List<String>>> getDatastream(){
        return Result.success(datastreamService.getAllDatastream());
    }

    @RequestMapping("/east")
    public Result<List<List<String>>> getEastDatastream(){
        return Result.success(datastreamService.getEastDatastream());
    }
    @RequestMapping("/offline")
    public Result<List<List<String>>> getOfflineDatastream(){
        return Result.success(datastreamService.getOfftimeDatastream());
    }
/*
* 柱状图接口
* */
    @RequestMapping("/eastbar")
    public Result<List<Float>> getEASTBarChartInfo(){
        return Result.success(datastreamService.getBarEASTInfo());
    }
}
