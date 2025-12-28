package com.scali.filesize.controller;

import com.scali.common.base.result.Result;
import com.scali.filesize.entity.SelectCondition;
import com.scali.filesize.entity.DatabaseCountByShot;
import com.scali.filesize.service.CountShotService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Async;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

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

    @PutMapping(value = "/getpoint")
    public Result<List<List<String>>> getpoint(@RequestBody @Validated SelectCondition selectCondition) throws ExecutionException, InterruptedException {
        return Result.success(countShotService.getCoordinate(selectCondition).get());
    }
    @RequestMapping("/getcountshot")
//    @Async
    public CompletableFuture<Result<List<DatabaseCountByShot>>> getAllCountshot(){
        return CompletableFuture.supplyAsync(() -> {
            List<DatabaseCountByShot> countShotList = countShotService.getCountShot();
            return Result.success(countShotList);
        }, taskExecutor);
    }

    @RequestMapping("/getcountshotByshot")
    public Result<DatabaseCountByShot> getCountshotByshot(String shot){
        return Result.success(countShotService.getCountShotByShot(shot));
    }
    /*
     * 统计信息
     *
     * */
    @PutMapping(value = "/statics")
    public Result<HashMap<String,Object>> getstatics(@RequestBody @Validated SelectCondition selectCondition){
        return Result.success(countShotService.getStaticsInfo(selectCondition));
    }

    @GetMapping("/sum")
    public Result<Double> getSumsize(){
        return Result.success(countShotService.getSumFileSize());
    }

    @PostMapping("/pig")
    public Result<HashMap<String, Double>> getMDSpiginfo(){
        return Result.success(countShotService.getMDSpiginfo());
    }
    @PostMapping("/table")
    public Result<List<HashMap<String,String>>> getMDSTableinfo(){
        return Result.success(countShotService.getMDSTableinfo());
    }
    @PostMapping("/activate")
    public Result<String> getTreeShot() {
        return Result.success(countShotService.getActivateShotsum());
    }
}
