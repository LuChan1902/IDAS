package com.scali.filesize.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.scali.filesize.entity.SelectCondition;
import com.scali.filesize.entity.DatabaseCountByShot;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;

/**
 * @Author:HE
 * @Date:Created in 22:15 2023/4/24
 * @Description:
 */

public interface CountShotService extends IService<DatabaseCountByShot> {
    public List<DatabaseCountByShot> getCountShot();

    public DatabaseCountByShot getCountShotByShot(String shot);

    public void insertCountByShot();

    public void insertCountByDay();

    public void insertCountByMonth();

    public void insertCountByYear();

    public Future<List<List<String>>> getCoordinate(SelectCondition selectCondition);

    public HashMap<String,Object> getStaticsInfo(SelectCondition selectCondition);

    public Double getSumFileSize();

    public  HashMap<String, Double> getMDSpiginfo();

    public String getActivateShotsum();

    public  List<HashMap<String, String>>  getMDSTableinfo();
}
