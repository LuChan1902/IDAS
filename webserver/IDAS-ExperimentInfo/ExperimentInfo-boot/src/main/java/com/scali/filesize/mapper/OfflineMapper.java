package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.DatabaseDatastreamOffline;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Author:HE
 * @Date:Created in 11:44 2023/6/25
 * @Description:
 */
@Mapper
public interface OfflineMapper  extends BaseMapper<DatabaseDatastreamOffline> {
}
