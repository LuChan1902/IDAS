package com.scali.filesize.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 11:38 2024/3/25
 * @Description:
 */
@Mapper
@DS("signal")
public interface WebscopecampaigninfoMapper {
    @Select("SELECT treeshot, shot_len FROM pcseast_tree_info")
    public List<HashMap<String,String>> getShotPulse();

    @Select("SELECT treeshot, pcrl01 FROM pcseast_tree_info")
    public List<HashMap<String,String>> getShotIP();

    @Select("select t.treename, count(s.tree_idx) as count from tree_t as t left join signal_t as s on s.tree_idx = t.tree_idx GROUP BY t.treename")
    public List<HashMap<String,Object>> getTreePiginfo();
}
