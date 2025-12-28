package com.scali.filesize.controller;

import com.scali.common.base.result.Result;
import com.scali.filesize.mapper.SystatusMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

/**
 * @Author:HE
 * @Date:Created in 14:24 2024/6/1
 * @Description: 查看数据处理子进程的运行状态 system_current_status表
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/status")
@Slf4j
public class StatusController {
    private final SystatusMapper systatusMapper;

    @PostMapping("/info")
    public Result<HashMap<String, Integer>> getSummaryPig() {
        return Result.success(systatusMapper.getSystemstatusinfo());
    }
}
