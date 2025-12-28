package com.scali.filesize.controller;

import com.scali.common.base.result.Result;
import com.scali.filesize.entity.CampaignSignalInfo;
import com.scali.filesize.service.CampService;
import com.scali.filesize.service.CampaignService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 15:48 2023/4/20
 * @Description:
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/camp")
@Slf4j
public class CampaignController {
    private final CampaignService campignService;
    private final CampService campService;
    @RequestMapping("/getall")
    public Result<List<CampaignSignalInfo>> getAll(){
        return Result.success(campignService.getAllCampaign());
    }


//    设定更新权限
    @PutMapping(value = "/updatebyId")
//    @PreAuthorize("@pms.hasPermission('sys:user:edit')")
    public Result<String> updatebyId(@RequestBody @Validated CampaignSignalInfo campignSignalInfo){
        boolean res = campignService.updateCampInfoById(campignSignalInfo);
        if(res){
            return Result.success("Update Success");
        }
        return Result.failed("Update Failed");
    }

    @GetMapping("/getCambyId/{id}")
    public Result<CampaignSignalInfo> getCambyId(@PathVariable("id") Integer id){
        return Result.success(campignService.getinfoByID(id));
    }

    @GetMapping("/allinfo")
    public Result<HashMap<String,Object>> get(){
        return Result.success(campignService.getAllInfo());
    }

    @PostMapping("/timeline")
    public Result<List<List<Object>>> getTimeLine(){
        return Result.success(campignService.getTimeLine());
    }


    @PostMapping("/shotinfo")
    public Result<List<List<String>>> getShotinfo(){
        return Result.success(campignService.getShotinfo());
    }


    @PostMapping("/pulse")
    public Result<List<List<String>>> getcamPulse(){
        return Result.success(campService.getCampPulseinfo());
    }
    @PostMapping("/ip")
    public Result<List<List<String>>> getcamIp(){
        return Result.success(campService.getCampIpinfo());
    }

}
