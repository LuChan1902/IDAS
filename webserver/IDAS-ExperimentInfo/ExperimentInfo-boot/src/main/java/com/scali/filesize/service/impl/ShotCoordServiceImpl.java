package com.scali.filesize.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.scali.filesize.entity.ShotCoordinateDetails;
import com.scali.filesize.mapper.ShotCoordinateMapper;
import com.scali.filesize.service.ShotCoordService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 17:36 2023/8/22
 * @Description:
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class ShotCoordServiceImpl extends ServiceImpl< ShotCoordinateMapper,ShotCoordinateDetails> implements ShotCoordService {
    @Override
    public List<String> getCoord() {
        return baseMapper.getCoord();
    }
}
