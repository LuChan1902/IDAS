package com.scali.filesize.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 18:10 2023/2/26
 * @Description:
 */
@DS("logbook")
@Mapper
public interface UserGroupMapper {
    @Select("SELECT user_group from user_group")
    public List<String> getUserGroupAll();
}
