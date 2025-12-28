package com.scali.filesize.controller;

import com.scali.common.base.result.Result;
import com.scali.filesize.entity.CampaignSignalInfo;
import com.scali.filesize.entity.OtherSysStorageInfo;
import com.scali.filesize.entity.OtherSysSubtree;
import com.scali.filesize.entity.SelectCondition;
import com.scali.filesize.service.OtherSysStorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author:HE
 * @Date:Created in 22:19 2023/6/27
 * @Description:
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/other")
@Slf4j
public class OtherSysInfoController {
    private final OtherSysStorageService otherSysStorageService;
    @PutMapping(value = "/getpoint")
    public Result<List<List<String>>> getdaq(@RequestBody @Validated SelectCondition selectCondition){
        return Result.success(otherSysStorageService.getselfDaqPoint(selectCondition));
    }

    @PostMapping("/selfinfo")
    public Result<List<OtherSysStorageInfo>> getselfinfo(@RequestBody(required = false) Integer sysid){
        if(null == sysid){
            sysid = 3;
        }
        return Result.success(otherSysStorageService.getSelfInfo(sysid));
    }
/*
* 自采系统可选表
* */
    @GetMapping("/selfdaqlist")
    public Result<List<HashMap<Integer,String>>> getselfdaqlist(Integer treeId){
//        return Result.success(otherSysStorageService.getSelfInfo(sysid));
        return Result.success(otherSysStorageService.getSelfdaqlist(treeId));
    }

    /*
    * 自采系统饼图数据
    * */
    @GetMapping("/pigInfo")
    public Result<Map<String, Object>> getPigInfo(){
//        return Result.success(otherSysStorageService.getSelfInfo(sysid));
        return Result.success(otherSysStorageService.getPigInfo());
    }
}
