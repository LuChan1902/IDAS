package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.ShotCoordinateDetails;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 17:32 2023/8/22
 * @Description:
 */
@Mapper
public interface ShotCoordinateMapper extends BaseMapper<ShotCoordinateDetails> {
    @Select("SELECT coord FROM shot_coordinate_details")
    public List<String> getCoord();
}
