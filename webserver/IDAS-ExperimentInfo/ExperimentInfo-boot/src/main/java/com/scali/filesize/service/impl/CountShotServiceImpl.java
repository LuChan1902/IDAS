package com.scali.filesize.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.scali.common.base.exception.BizException;
import com.scali.common.base.result.ResultCode;
import com.scali.filesize.entity.*;
import com.scali.filesize.mapper.*;
import com.scali.filesize.service.CountShotService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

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

    private final CountDayMapper countDayMapper;
    private final CountMonthMapper countMonthMapper;
    private final CountYearMapper countYearMapper;
    private final CountByDayEastMapper countByDayEastMapper;
    private final CountByDayEast1Mapper countByDayEast1Mapper;

    private final SummaryMapper summaryMapper;

    private final CountCampMapper countCampMapper;
    private final DatabasestatisticsMapper databasestatisticsMapper;
    public List<DatabaseCountByShot> getCountShot(){
        return countShotMapper.getCountShot();
    }

    public DatabaseCountByShot getCountShotByShot(String shot){
        return countShotMapper.getCountShotByshot(shot);
    }

    @Override
    public void insertCountByShot() {
/*
* insert into count_by_shot(shot_num,shot_size,count) select shot,sum(fsize)/1073741824,count(*) as count from east_metadatas group by shot;
* 简化操作。先从east_metadatas中取全部值，然后通过扫描east_1_metadatas,炮号存在更新数值，不存在就插入。
* countbyshot表没有shot_count这个参数【其他表格都有】
*
* */
        List<DatabaseCountByShot> list = countShotMapper.getMetadata1ByShot();
        for (DatabaseCountByShot count:list){
            DatabaseCountByShot cmeta = countShotMapper.getAllByshot(count.getShotNum());
            if(cmeta == null){
                this.save(count);
            }else {
                count.setCount(cmeta.getCount()+count.getCount());
                count.setId(cmeta.getId());
                double countsize = count.getShotSize();
                count.setShotSize(countsize+cmeta.getShotSize());
                this.updateById(count);
            }
        }
    }

    @Override
    public void insertCountByDay() {
        List<DatabaseCountByDay> list = countDayMapper.getMetadataByDay();
        List<String> cd = countDayMapper.getx();
        List<String> cd1 = countByDayEastMapper.getDtimeList();
        List<String> cd2 = countByDayEast1Mapper.getDtimeList();

        for(DatabaseCountByDay count : list){
            String date = count.getDtime();
            if(!cd.contains(date)){
                DatabaseCountByDay count1 = countDayMapper.getMetadata1ByDay(date);
                if(count1.getCount() != 0){
                    DatabaseCountByDay res = new DatabaseCountByDay();
                    res.setShotCount(count.getShotCount());
                    res.setDtime(date);
                    res.setDsize(count1.getDsize()+count.getDsize());
                    res.setCount(count1.getCount()+count.getCount());
                    countDayMapper.insert(res);
                }
            }
            if(!cd1.contains(date))
            {
                DatabaseCountByDayEast count1 = new DatabaseCountByDayEast();
                count1.setDtime(date);
                count1.setShotCount(count.getShotCount());
                count1.setDsize(count.getDsize());
                count1.setCount(count.getCount());
                countByDayEastMapper.insert(count1);
            }
            if(!cd2.contains(date)){
                DatabaseCountByDay count1 = countDayMapper.getMetadata1ByDay(date);
                if(count1.getCount() != 0){
                    DatabaseCountByDayEast1 countByDayEast1 = new DatabaseCountByDayEast1();
                    countByDayEast1.setDtime(date);
                    countByDayEast1.setShotCount(count1.getShotCount());
                    countByDayEast1.setDsize(count1.getDsize());
                    countByDayEast1.setCount(count1.getCount());
                    countByDayEast1Mapper.insert(countByDayEast1);
                }
            }
        }
    }

    @Override
    public void insertCountByMonth() {
        List<DatabaseCountByMonth> list = countMonthMapper.getMetadataByMonth();
        for(DatabaseCountByMonth count : list){
            String date = count.getMtime();
            int county = countMonthMapper.selectCount(new LambdaQueryWrapper<DatabaseCountByMonth>().eq(DatabaseCountByMonth::getMtime, date));
            if(county < 3){
                List<String> subtree = countYearMapper.getSubtree(date);
                if(!subtree.contains("all")){
                    DatabaseCountByMonth m1 = countMonthMapper.getMetadata1ByDay(date);
                    DatabaseCountByMonth res = new DatabaseCountByMonth();
                    res.setShotCount(count.getShotCount());
                    res.setMtime(date);
                    res.setCount(count.getCount()+m1.getCount());
                    res.setMsize(count.getMsize()+m1.getMsize());
                    res.setSubtree("0");
                    countMonthMapper.insert(res);
                }
                if(!subtree.contains("east")){
                    count.setSubtree("1");
                    countMonthMapper.insert(count);
                }
                if(!subtree.contains("east_1")){
                    DatabaseCountByMonth y1 = countMonthMapper.getMetadata1ByDay(date);
                    y1.setMtime(date);
                    y1.setSubtree("2");
                    countMonthMapper.insert(y1);
                }
            }

        }
    }

    @Override
    public void insertCountByYear() {
        List<DatabaseCountByYear> list = countYearMapper.getMetadataByYear();
        for(DatabaseCountByYear count : list){
            String date = count.getYtime();
            int county = countYearMapper.selectCount(new LambdaQueryWrapper<DatabaseCountByYear>().eq(DatabaseCountByYear::getYtime, date));
            /*
            * 添加subtree字段，判断数据来源
            * */
            if(county < 3){
                List<String> subtree = countYearMapper.getSubtree(date);
                if(!subtree.contains("all")){
                    DatabaseCountByYear y1 = countYearMapper.getMetadata1ByYear(date);
                    DatabaseCountByYear res = new DatabaseCountByYear();
                    res.setYtime(date);
                    res.setShotCount(count.getShotCount());
                    res.setCount(count.getCount()+y1.getCount());
                    res.setYsize(count.getYsize()+y1.getYsize());
                    res.setSubtree("0");
                    countYearMapper.insert(res);
                }
                if(!subtree.contains("east")){
                    count.setSubtree("1");
                    countYearMapper.insert(count);
                }
                if(!subtree.contains("east_1")){
                    DatabaseCountByYear y1 = countYearMapper.getMetadata1ByYear(date);
                    y1.setYtime(date);
                    y1.setSubtree("2");
                    countYearMapper.insert(y1);
                }
            }

        }
    }

//获取前端显示图表坐标
    @Override
    @Async("asyncExecutor")
    public Future<List<List<String>>> getCoordinate(SelectCondition selectCondition) {
        List<List<String>> result = new ArrayList<>();
        List<String> x = new ArrayList<>();
        List<String> y = new ArrayList<>();
        long startTime = 0L;
        if (selectCondition.getFunId() == 1) {
            List<HashMap<String, String>> campInfoList = countYearMapper.getCampInfo(selectCondition.getSubId());
            for (HashMap<String,String> map:campInfoList){
                x.add(map.get("ytime"));
                y.add(map.get("ysize"));
            }
        }
        else if (selectCondition.getFunId() == 2) {
            List<HashMap<String, String>> campInfoList = countMonthMapper.getCampInfo(selectCondition.getSubId());
            for (HashMap<String,String> map:campInfoList){
                x.add(map.get("mtime"));
                y.add(map.get("msize"));
            }
        }
        else if (selectCondition.getFunId() == 3) {
            List<HashMap<String,String>> campInfoList = new ArrayList<>();
            if(selectCondition.getSubId() == null || selectCondition.getSubId() == 0){
                campInfoList = countDayMapper.getpoint();
            }
            else if(selectCondition.getSubId() == 1){
                campInfoList = countByDayEastMapper.getpoint();
            }else if(selectCondition.getSubId() == 2){
                campInfoList = countByDayEast1Mapper.getpoint();
            }else {
                throw new BizException(ResultCode.PARAM_ERROR);
            }
            for (HashMap<String,String> map:campInfoList){
                x.add(map.get("dtime"));
                y.add(map.get("dsize"));
            }
        }
        else if (selectCondition.getFunId() == 4) {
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
        else if (selectCondition.getFunId() == 5) {
            List<HashMap<String, String>> campInfoList = new ArrayList<>();
            if (selectCondition.getSubId() == null || selectCondition.getSubId() == 0) {
                campInfoList = countCampMapper.getpoint();
            } else if (selectCondition.getSubId() == 1) {
                campInfoList = countCampMapper.getcameastpoint();
            } else if (selectCondition.getSubId() == 2) {
                campInfoList = countCampMapper.getcameast1point();
            } else {
//               前端弹窗报错
                throw new BizException(ResultCode.PARAM_ERROR);
            }
            for (HashMap<String, String> map : campInfoList) {
                x.add(map.get("camp_id"));
                y.add(map.get("camp_size"));
            }
        }
        result.add(x);
        result.add(y);
        System.out.println(System.currentTimeMillis()-startTime);
        return new AsyncResult<>(result);
    }

    @Override
    public HashMap<String, Object> getStaticsInfo(SelectCondition selectCondition) {
        HashMap<String,Object> res = new HashMap<>();
        DatabaseStatisticsInfo databaseStatisticsInfo = databasestatisticsMapper.getstaticsDatabaseinfo();
        res.put("s_count",databaseStatisticsInfo.getValidShotSum());
        if(1 == selectCondition.getSubId()){
//            east子树
            res.put("size_sum",summaryMapper.getEastTotal(1));
            res.put("f_count",summaryMapper.getCountfile(1));
        } else if (2 == selectCondition.getSubId()) {
//            east_1子树
            res.put("size_sum",summaryMapper.getEastTotal(2));
            res.put("f_count",summaryMapper.getCountfile(2));
        }else {
            res.put("size_sum", databaseStatisticsInfo.getMdsStorageTotal());
            res.put("f_count",summaryMapper.getCountfile(0));
        }
        return res;
//        if(selectCondition.getFunId() == 1){
//            return summaryMapper.getStaticByYear(selectCondition.getSubId());
//        } else if (selectCondition.getFunId() == 2) {
//            return summaryMapper.getStaticByMonth(selectCondition.getSubId());
//        } else if (selectCondition.getFunId() == 3) {
//            switch (selectCondition.getSubId()){
//                case 0:
//                    return summaryMapper.getStaticByDay();
//                case 1:
//                    return summaryMapper.getStaticByDayEast();
//                case 2:
//                    return summaryMapper.getStaticByDayEast1();
//                default:
//                    throw new BizException(ResultCode.PARAM_ERROR);
//            }
//        }else if (selectCondition.getFunId() == 4) {
//            switch (selectCondition.getSubId()){
//                case 0:
//                    return summaryMapper.getStaticByShot();
//                case 1:
//                    return summaryMapper.getStaticByShotEast();
//                case 2:
//                    return summaryMapper.getStaticByShotEast1();
//                default:
//                    throw new BizException(ResultCode.PARAM_ERROR);
//            }
//        }
//        else if (selectCondition.getFunId() == 5) {
//            switch (selectCondition.getSubId()){
//                case 0:
//                    return summaryMapper.getStaticByCamp();
//                case 1:
//                    return summaryMapper.getStaticByCampEast();
//                case 2:
//                    return summaryMapper.getStaticByCampEast1();
//                default:
//                    throw new BizException(ResultCode.PARAM_ERROR);
//            }
//        }
//        return null;
    }

    @Override
    public Double getSumFileSize() {
        return summaryMapper.getSumFilesize();
    }

    @Override
    public HashMap<String, Double> getMDSpiginfo() {
//        east数据
//        HashMap<String,Double> countbyYeareastinfo = summaryMapper.getPigInfo(1);
//        HashMap<String,Double> countbyYeareast1info = summaryMapper.getPigInfo(2);
        HashMap<String, Double> res = new HashMap<>();
//        res.put("east",countbyYeareastinfo.get("size_sum"));
//        res.put("east_1",countbyYeareast1info.get("size_sum"));
        List<HashMap<String,Object>> mdsTreeList = summaryMapper.getTreePiginfo();
        for(HashMap<String,Object>  mdsTree : mdsTreeList){
            res.put((String) mdsTree.get("tree_name"), (Double) mdsTree.get("tree_size"));
        }
        return res;
    }

    @Override
    public String getActivateShotsum() {
        return databasestatisticsMapper.getstaticsDatabaseinfo().getValidShotSum().toString();
    }

    @Override
    public List<HashMap<String,String>>  getMDSTableinfo() {
        return summaryMapper.getTreeTableinfo();
    }
}
