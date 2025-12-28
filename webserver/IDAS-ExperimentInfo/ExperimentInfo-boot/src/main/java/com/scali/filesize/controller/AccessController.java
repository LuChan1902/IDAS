package com.scali.filesize.controller;

import com.scali.common.base.result.Result;
import com.scali.filesize.service.AccessService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author:HE
 * @Date:Created in 17:13 2023/8/23
 * @Description:
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/access")
@Slf4j
public class AccessController {
    private final AccessService accessService;
    /*
    * access users页面饼图数据
    * */
    @GetMapping("/internal")
    public Result<Map<String, Object>> getInPig(){
        return Result.success(accessService.getInPig());
    }
    @GetMapping("/external")
    public Result<Map<String, Object>> getExPig(){
        return Result.success(accessService.getExPig());
    }

    /*
     * access users页面标签数据
     * */
    @GetMapping("/tab")
    public Result<List<Integer>> getTabInfo(){
        return Result.success(accessService.getUserInfo());
    }

    /*
     * gate 页面标签数据
     * */
    @GetMapping("/gate")
    public Result< List<HashMap<String,Integer>>> getGateInfo(){
        return Result.success(accessService.getGateOnlineInfo());
    }

    /*
     * cs 页面标签数据
     * */
    @GetMapping("/cs")
    public Result< List<HashMap<String,Integer>>> getCSInfo(){
        return Result.success(accessService.getCsOnlineInfo());
    }
    @GetMapping("/cspig")
    public Result<Map<String, Integer>> getCspig(){
        return Result.success(accessService.getCsPig());
    }

    @GetMapping("/gatepig")
    public Result<Map<String, Integer>> getGatepig(){
        return Result.success(accessService.getGatePig());
    }

    /*
    * mds页数据
    * */
    @GetMapping("/mds")
    public Result< List<HashMap<String,Integer>>> getMdsInfo(){
        return Result.success(accessService.getMdsOnlineInfo());
    }
}
