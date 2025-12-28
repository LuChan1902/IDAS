package com.scali.experiment.text.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.scali.experiment.text.entity.DatabaseCountByShot;
import com.scali.experiment.text.entity.SelectCondition;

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


    public Future<List<List<String>>> getCoordinate(SelectCondition selectCondition);

    public List<List<String>> getCoordinate1(SelectCondition selectCondition);
    public List<List<String>> getCoordinate2(SelectCondition selectCondition);
    public CompletableFuture<List<List<String>>> getShotListAsync(SelectCondition selectCondition);
    public Future<List<List<String>>> getCoordinate3(SelectCondition selectCondition);

}
