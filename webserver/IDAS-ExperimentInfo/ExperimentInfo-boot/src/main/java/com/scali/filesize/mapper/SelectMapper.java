package com.scali.filesize.mapper;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.scali.filesize.entity.PcsSignalInfo;
import com.scali.filesize.entity.QueryInfo;
import com.scali.filesize.entity.Tree;
import com.scali.filesize.entity.TreeT;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;

@Mapper
@Repository
@DS("signal")
public interface SelectMapper {
    // 查询表server_t
    @Select("SELECT ip,ip_idx FROM `server_t`")
    List<HashMap<String, Object>> selectIp();
    // 查询表server_t
    @Select("select ip from server_t order by ip")
    List<String> selectIps();
    // 根据ip查询表tree_t
    @Select("SELECT  tree_t.treename,tree_t.memo FROM server_t  LEFT JOIN tree_t ON server_t.ip_idx = tree_t.ip_idx WHERE server_t.ip = #{serverIp}")
    List<HashMap<String, Object>> selectTree(String serverIp);
    // 查询最新炮号
    @Select("SELECT treeshot FROM `new_shot`")
    String selectNewShot();
    @Select("select s.signame,s.memo,s.sig_pos,s.sigunit,t.treename from signal_t s left join tree_t t on s.tree_idx = t.tree_idx where s.tree_idx = #{idx}")
    List<PcsSignalInfo> getPcsSignalInfo(int idx);
    @Select("<script> "+
        "select s.signame,s.memo,s.sig_pos,s.sigunit,t.treename from signal_t s left join tree_t t on s.tree_idx = t.tree_idx " +
        "<where> " +
        "<if test='queryInfo.name != null and queryInfo.name != \"\"'>AND s.signame LIKE CONCAT('%',#{queryInfo.name},'%')</if> " +
        "<if test='queryInfo.idx != null and queryInfo.idx != \"\"'>AND s.tree_idx = #{queryInfo.idx}</if> " +
        "</where> "+
        "order by s.signame "+
        "</script>")
    List<PcsSignalInfo> getPcsSignal(@Param("queryInfo") QueryInfo queryInfo);
    // 获取信号名称
    @Select("select signame from signal_t where #{fieldName} = #{fieldValue} order by signame")
    List<String> getSignalName(String fieldName, String fieldValue);
    // 获取信号名称
    @Select("select signame from signal_t where #{fieldName} = #{fieldValue} order by signame limit 1")
    String getSignalNameLimit(String fieldName, String fieldValue);
    // 获取信号
    @Select("select * from signal_t where #{fieldName} = #{fieldValue} order by signame")
    List<HashMap<String, Object>> getAllFieldOfSignalName(String fieldName, String fieldValue);
    // 获取信号
    @Select("select * from signal_t where #{fieldName} = #{fieldValue} order by signame limit 1")
    HashMap<String, Object> getAllFieldOfSignalNameLimit(String fieldName, String fieldValue);
    // 获取所有树的名称
    @Select("select treename from tree_t order by treename")
    List<String> getTreeName();


    // 获得pcseast_tree树信息
    @Select("select pcrl01, shot_len, curr_time, iv from pcseast_tree_info where treeshot = #{treeshot}")
    Tree getInfoFromPCSEast_Tree(String treeshot);
    @Select("select tree_idx,treename from tree_t")
    List<TreeT> getTreeInfo();
    // 获取第一层树的信息
    @Select("select r_name,r_idx from tree_level_1 order by r_name")
    List<HashMap<String, Object>> getTreeLevelOne();

    // 获取第二层树的信息
    @Select("select r_name ,r1_idx from tree_level_2 where r_idx = #{r_idx}")
    List<HashMap<String, Object>> getTreeLevelTwo(String r_idx);

    // 获取第三层树的信息
    @Select("select r_name,r2_idx from tree_level_3 where r1_idx = #{r1_idx}")
    List<HashMap<String, Object>> getTreeLevelThree(String r1_idx);
    // 获取第一层East树的信息
    @Select("select r_name,r_idx from east_level_1 order by r_name")
    List<HashMap<String, Object>> getEastTreeLevelOne();

    @Select("select * from server_t")
    List<HashMap<String, Object>> getAllFieldOfServer();

    @Select("select * from tree_t")
    List<HashMap<String, Object>> getAllFieldOfTree();
}
