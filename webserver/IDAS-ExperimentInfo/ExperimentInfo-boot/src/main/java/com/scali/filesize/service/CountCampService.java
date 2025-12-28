package com.scali.filesize.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.scali.filesize.entity.DatabaseCountByCampaign;

/**
 * @Author:HE
 * @Date:Created in 11:29 2023/5/10
 * @Description:
 */
public interface CountCampService  extends IService<DatabaseCountByCampaign> {
    public void insertCountByCamp();

    public void insertEastCountByCamp();

    public void insertEast1CountByCamp();
}
