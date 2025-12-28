package com.scali.experiment.text.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.scali.common.base.exception.BizException;
import com.scali.common.base.result.ResultCode;
import com.scali.experiment.text.entity.DatabaseCountByShot;
import com.scali.experiment.text.entity.DatabaseCountshotByselect;
import com.scali.experiment.text.entity.SelectCondition;
import com.scali.experiment.text.mapper.CountShotMapper;
import com.scali.experiment.text.service.CountShotService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/**
 * @Author:HE
 * @Date:Created in 22:23 2023/4/11
 * @Description:
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class CountShotServiceImpl extends ServiceImpl<CountShotMapper, DatabaseCountByShot> implements CountShotService {
    private final CountShotMapper countShotMapper;

    public List<DatabaseCountByShot> getCountShot(){
        return countShotMapper.getCountShot();
    }

    public DatabaseCountByShot getCountShotByShot(String shot){
        return countShotMapper.getCountShotByshot(shot);
    }

//获取前端显示图表坐标
    @Override
    @Async("asyncExecutor")
    public Future<List<List<String>>> getCoordinate(SelectCondition selectCondition) {
        List<List<String>> result = new ArrayList<>();
        List<String> x = new ArrayList<>();
        List<String> y = new ArrayList<>();
        long startTime = 0L;
        if (selectCondition.getFunId() == 4) {
            startTime = System.currentTimeMillis();
            List<DatabaseCountshotByselect> campInfoList;
            if(selectCondition.getSubId() == null || selectCondition.getSubId() == 0){
//                x = countShotMapper.getCountshotnum();
//                y = countShotMapper.getCountshotsize(x.size());
                campInfoList = countShotMapper.getpoint();
            }
            else if(selectCondition.getSubId() == 1){
                campInfoList = countShotMapper.geteastpoint();
//                x = countShotMapper.geteastCountshotnum();
//                y = countShotMapper.geteastCountshotsize(x.size());
            }else if(selectCondition.getSubId() == 2){
                campInfoList = countShotMapper.geteast1point();
//                x = countShotMapper.geteastCountshotnum();
//                y = countShotMapper.geteastCountshotsize(x.size());
            }else {
                throw new BizException(ResultCode.PARAM_ERROR);
            }
            for (DatabaseCountshotByselect map:campInfoList){
                x.add(String.valueOf(map.getShotNum()));
                y.add(String.valueOf(map.getShotSize()));
            }

        }
        result.add(x);
        result.add(y);
        System.out.println(System.currentTimeMillis()-startTime);
        return new AsyncResult<>(result);
    }
    @Qualifier("asyncExecutor")
    private final Executor taskExecutor;
    public CompletableFuture<List<List<String>>> getShotListAsync(SelectCondition selectCondition) {
        return CompletableFuture.supplyAsync(() -> {
            List<DatabaseCountshotByselect> entityList = countShotMapper.getpoint();
            List<String> x = new ArrayList<>();
            List<String> y = new ArrayList<>();
            List<List<String>> result = new ArrayList<>();
            for (DatabaseCountshotByselect entity : entityList) {
                x.add(String.valueOf(entity.getShotNum()));
                y.add(String.valueOf(entity.getShotSize()));
            }
            result.add(x);
            result.add(y);
            return result;
        }, taskExecutor);
    }
    @Override
    public List<List<String>> getCoordinate1(SelectCondition selectCondition) {
        List<List<String>> result = new ArrayList<>();
        List<String> x = new ArrayList<>();
        List<String> y = new ArrayList<>();
        long startTime = System.currentTimeMillis();
        List<DatabaseCountshotByselect> campInfoList = countShotMapper.getpoint();
//        if (selectCondition.getFunId() == 4) {
//            startTime = System.currentTimeMillis();
//            List<DatabaseCountshotByselect> campInfoList = countShotMapper.getpoint();;
//            if(selectCondition.getSubId() == null || selectCondition.getSubId() == 0){
////                x = countShotMapper.getCountshotnum();
////                y = countShotMapper.getCountshotsize(x.size());
//                campInfoList = countShotMapper.getpoint();
//            }
//            else if(selectCondition.getSubId() == 1){
//                campInfoList = countShotMapper.geteastpoint();
////                x = countShotMapper.geteastCountshotnum();
////                y = countShotMapper.geteastCountshotsize(x.size());
//            }else if(selectCondition.getSubId() == 2){
//                campInfoList = countShotMapper.geteast1point();
////                x = countShotMapper.geteastCountshotnum();
////                y = countShotMapper.geteastCountshotsize(x.size());
//            }else {
//                throw new BizException(ResultCode.PARAM_ERROR);
//            }
//            for (DatabaseCountshotByselect map:campInfoList){
//                x.add(String.valueOf(map.getShotNum()));
//                y.add(String.valueOf(map.getShotSize()));
//            }

//        }
        for (DatabaseCountshotByselect map:campInfoList){
            x.add(String.valueOf(map.getShotNum()));
            y.add(String.valueOf(map.getShotSize()));
        }
        result.add(x);
        result.add(y);
        System.out.println(System.currentTimeMillis()-startTime);
        return result;
    }

    @Override
    public List<List<String>> getCoordinate2(SelectCondition selectCondition) {
        List<List<String>> result = new ArrayList<>();
        List<String> x = new ArrayList<>();
        List<String> y = new ArrayList<>();
        long startTime = 0L;
        if (selectCondition.getFunId() == 4) {
            startTime = System.currentTimeMillis();
            if(selectCondition.getSubId() == null || selectCondition.getSubId() == 0){
                x = countShotMapper.getCountshotnum();
                y = countShotMapper.getCountshotsize(x.size());
            }
            else if(selectCondition.getSubId() == 1){
                x = countShotMapper.geteastCountshotnum();
                y = countShotMapper.geteastCountshotsize(x.size());
            }else if(selectCondition.getSubId() == 2){
                x = countShotMapper.geteastCountshotnum();
                y = countShotMapper.geteastCountshotsize(x.size());
            }else {
                throw new BizException(ResultCode.PARAM_ERROR);
            }
        }
        result.add(x);
        result.add(y);
        System.out.println(System.currentTimeMillis()-startTime);
        return result;
    }
    @Override
    @Async("asyncExecutor")
    public Future<List<List<String>>> getCoordinate3(SelectCondition selectCondition) {
        List<List<String>> result = new ArrayList<>();
        List<String> x = new ArrayList<>();
        List<String> y = new ArrayList<>();
        long startTime = 0L;
        if (selectCondition.getFunId() == 4) {
            startTime = System.currentTimeMillis();
            if(selectCondition.getSubId() == null || selectCondition.getSubId() == 0){
                x = countShotMapper.getCountshotnum();
                y = countShotMapper.getCountshotsize(x.size());
            }
            else if(selectCondition.getSubId() == 1){
                x = countShotMapper.geteastCountshotnum();
                y = countShotMapper.geteastCountshotsize(x.size());
            }else if(selectCondition.getSubId() == 2){
                x = countShotMapper.geteastCountshotnum();
                y = countShotMapper.geteastCountshotsize(x.size());
            }else {
                throw new BizException(ResultCode.PARAM_ERROR);
            }
        }
        result.add(x);
        result.add(y);
        System.out.println(System.currentTimeMillis()-startTime);
        return new AsyncResult<>(result);
    }
}
