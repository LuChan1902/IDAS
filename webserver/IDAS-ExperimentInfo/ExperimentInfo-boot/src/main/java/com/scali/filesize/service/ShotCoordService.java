package com.scali.filesize.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.scali.filesize.entity.ShotCoordinateDetails;

import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 17:35 2023/8/22
 * @Description:
 */
public interface ShotCoordService  extends IService<ShotCoordinateDetails> {
    public List<String> getCoord();
}
