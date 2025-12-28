package com.scali.filesize.controller;

import com.scali.common.base.result.Result;
import com.scali.filesize.service.MetadataService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author:HE
 * @Date:Created in 22:20 2024/3/31
 * @Description:
 */
@RestController
@Slf4j
@RequestMapping("/meta")
@RequiredArgsConstructor
public class MetadataController {

    private final MetadataService metadataService;
    @PostMapping(value = "/shotlist")
    public Result<List<HashMap<String,Object>>> getpoint(@RequestBody Map<String, Object> requestData){
        return Result.success(metadataService.getShotinfolist((Integer) requestData.get("pageId"), (String) requestData.get("orderFun"), (String) requestData.get("propFun")));
    }

    @GetMapping(value = "/pagesum")
    public Result<Integer> getPagesum(){
        return Result.success(metadataService.getPagesum());
    }
}
