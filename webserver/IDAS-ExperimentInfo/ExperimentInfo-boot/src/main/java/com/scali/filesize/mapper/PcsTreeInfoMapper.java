package com.scali.filesize.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 10:50 2023/6/26
 * @Description:
 */
@DS("signal")
@Mapper
public interface PcsTreeInfoMapper {
    @Select("SELECT treeshot,curr_time FROM pcseast_tree_info WHERE treeshot <= #{shotNum} limit 2")
    List<HashMap<String, Object>> getPcsTreeInfo(Integer shotNum);

    @Select("<script> "+
            "select count(*) from signal_t s left join tree_t t on s.tree_idx = t.tree_idx " +
            "<where> " +
            "<if test='idx != null and idx != \"\"'>AND s.tree_idx = #{queryInfo.idx}</if> " +
            "</where> "+
            "</script>")
    Integer getSignalNumber(String idx);
}
