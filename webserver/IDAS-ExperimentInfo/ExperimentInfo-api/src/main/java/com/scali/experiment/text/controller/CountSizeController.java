package com.scali.experiment.text.controller;


import com.scali.common.base.result.Result;
import com.scali.experiment.text.entity.SelectCondition;
import com.scali.experiment.text.service.CountShotService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/**
 * @Author:HE
 * @Date:Created in 22:08 2023/4/24
 * @Description:
 */
@RestController
@Slf4j
@RequestMapping("/filesize")
@RequiredArgsConstructor
public class CountSizeController {
    
    private final CountShotService countShotService;

    @Qualifier("asyncExecutor")
    private final Executor taskExecutor;

    /* 取两次,索引没有带来特别好的性能，所以取消索引*/
    @PutMapping(value = "/getpoint4")
    public Result<List<List<String>>> getpoint4(@RequestBody @Validated SelectCondition selectCondition) {
        return Result.success(countShotService. getCoordinate2(selectCondition));
    }
    /* 取1次*/
    @PutMapping(value = "/getpoint5")
    public Result<List<List<String>>> getpoint5(@RequestBody @Validated SelectCondition selectCondition) {
        return Result.success(countShotService.getCoordinate1(selectCondition));
    }


    @PutMapping(value = "/getpoint")
    public List<List<String>> getpoint(@RequestBody @Validated SelectCondition selectCondition) {
        return countShotService. getCoordinate2(selectCondition);
    }
    /* 取1次*/
    @PutMapping(value = "/getpoint1")
    public List<List<String>> getpoint1(@RequestBody @Validated SelectCondition selectCondition) {
        return countShotService.getCoordinate1(selectCondition);
    }
}
