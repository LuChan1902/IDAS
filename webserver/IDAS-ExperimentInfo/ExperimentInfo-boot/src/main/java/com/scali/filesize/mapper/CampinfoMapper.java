package com.scali.filesize.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 12:10 2024/1/4
 * @Description:
 */

@DS("logbook")
@Mapper
public interface CampinfoMapper {
    @Select("SELECT treeshot, shot_len FROM pcseast_tree_info ORDER BY treeshot")
    public List<HashMap<String,String>> getShotPulse();

    @Select("SELECT treeshot, pcrl01 FROM pcseast_tree_info ORDER BY treeshot")
    public List<HashMap<String,String>> getShotIP();

}
