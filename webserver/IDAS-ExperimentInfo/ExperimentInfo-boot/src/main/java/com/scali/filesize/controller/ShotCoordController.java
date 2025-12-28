package com.scali.filesize.controller;

import com.scali.common.base.result.Result;
import com.scali.filesize.service.ShotCoordService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.protocol.types.Field;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

/**
 * @Author:HE
 * @Date:Created in 17:43 2023/8/22
 * @Description:
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/coord")
@Slf4j
public class ShotCoordController {
    private final ShotCoordService shotCoordService;

    @Qualifier("asyncExecutor")
    private final Executor taskExecutor;

    @GetMapping("/shotcoord")
    public CompletableFuture<Result<List<String>>> getCoord(){
        return CompletableFuture.supplyAsync(() -> {
            List<String> coordList = shotCoordService.getCoord();
            return Result.success(coordList);
        }, taskExecutor);
//        return Result.success();
    }
}
