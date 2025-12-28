package com.scali.filesize.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.scali.filesize.entity.SelectInfo;
import com.scali.filesize.entity.SelectValueByCondition;
import com.scali.filesize.entity.pcseast_tree;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.HashMap;
import java.util.List;
@DS("logbook")
@Mapper
public interface PcseastTreeMapper extends BaseMapper<pcseast_tree> {

    @Select("SELECT treeid,treeshot,density,shot_len,ip,pcrl01,pcrl02,mal_condition,shot_type,iv,short_summary,summary_name,curr_time FROM pcseast_tree_info order by treeid desc")
//    public Cursor<pcseast_tree> getPcsTreeAll();
    public List<pcseast_tree> getPcsTreeAll();

    @Select("SELECT treeid,treeshot,density,shot_len,ip,pcrl01,pcrl02,mal_condition,shot_type,iv,short_summary,summary_name,curr_time FROM pcseast_tree_info order by treeid desc limit 1")
    public pcseast_tree getPcsTreeTOP();

    @Select("SELECT treeid,treeshot,density,shot_len,ip,pcrl01,pcrl02,mal_condition,shot_type,iv,short_summary,summary_name,curr_time FROM pcseast_tree_info WHERE treeshot = #{treeshot}")
    public pcseast_tree getPcseastreeinfo(@Param("treeshot") int treeshot);

    @Select("select disrup_reason from pcseast_tree_info where treeshot= #{treeshot}")
    public String getdisrup_reason(@Param("treeshot") int treeshot);

    @Select("update pcseast_tree_info set enable = #{enable1} where treeshot = #{treeshot}")
    public int updateenable(@Param("treeshot") int treeshot,@Param("enable1") String enable1);
//    String condition = "WHERE pcseast_tree_info.treeshot=10000";
//    拼接接口
    @Select("<script> "+
            "select pcseast_tree_info.treeshot, username,comment,user_group,pcrl01,density ,shot_len,curr_time FROM " +
            "pcseast_tree_info left join pcseast_lyb_info on pcseast_lyb_info.treeshot=pcseast_tree_info.treeshot " +
            "<where> "+
            "<if test='selectInfo.startport != null and selectInfo.startport != \"\" and selectInfo.endport != null and selectInfo.endport != \"\"'>AND pcseast_tree_info.treeshot between #{selectInfo.startport} and #{selectInfo.endport}</if> " +
            "<if test='selectInfo.logic1 == 1 and selectInfo.keyword != null and selectInfo.keyword != \"\"'>AND comment LIKE CONCAT('%',#{selectInfo.keyword},'%') </if> "+
            "<if test='selectInfo.logic1 == 2 and selectInfo.keyword != null and selectInfo.keyword != \"\"'>OR comment LIKE CONCAT('%',#{selectInfo.keyword},'%')</if> "+
//              and
            "<if test='selectInfo.logic2 == 1'>" +
//            ip
                "<if test='selectInfo.bythreecondition == 1'>" +
                    "<if test='selectInfo.comparecondition1 == 1 and selectInfo.comparevalue1 != null and selectInfo.comparevalue1 != \"\"'>AND pcrl01 <![CDATA[ > ]]> #{selectInfo.comparevalue1} </if> " +
                    "<if test='selectInfo.comparecondition1 == 2 and selectInfo.comparevalue1 != null and selectInfo.comparevalue1 != \"\"'>AND pcrl01 <![CDATA[ < ]]> #{selectInfo.comparevalue1} </if> " +
                    "<if test='selectInfo.comparecondition1 == 3 and selectInfo.comparestartvalue != null and selectInfo.comparestartvalue != \"\" and selectInfo.compareendvalue != null and selectInfo.compareendvalue != \"\"' >AND pcrl01 between #{selectInfo.comparestartvalue} and #{selectInfo.compareendvalue}</if>"+
                "</if>" +
//            hcn
                "<if test='selectInfo.bythreecondition == 2'>" +
                    "<if test='selectInfo.comparecondition1 == 1 and selectInfo.comparevalue1 != null and selectInfo.comparevalue1 != \"\"'>AND density <![CDATA[ > ]]> #{selectInfo.comparevalue1} </if> " +
                    "<if test='selectInfo.comparecondition1 == 2 and selectInfo.comparevalue1 != null and selectInfo.comparevalue1 != \"\"'>AND density <![CDATA[ < ]]> #{selectInfo.comparevalue1} </if> " +
                    "<if test='selectInfo.comparecondition1 == 3 and selectInfo.comparestartvalue != null and selectInfo.comparestartvalue != \"\" and selectInfo.compareendvalue != null and selectInfo.compareendvalue != \"\"' >AND density between #{selectInfo.comparestartvalue} and #{selectInfo.compareendvalue}</if>"+
                "</if>" +
//            shotlen
                "<if test='selectInfo.bythreecondition == 3'>" +
                    "<if test='selectInfo.comparecondition1 == 1 and selectInfo.comparevalue1 != null and selectInfo.comparevalue1 != \"\"'>AND shot_len <![CDATA[ > ]]> #{selectInfo.comparevalue1} </if> " +
                    "<if test='selectInfo.comparecondition1 == 2 and selectInfo.comparevalue1 != null and selectInfo.comparevalue1 != \"\"'>AND shot_len <![CDATA[ < ]]> #{selectInfo.comparevalue1} </if> " +
                    "<if test='selectInfo.comparecondition1 == 3 and selectInfo.comparestartvalue != null and selectInfo.comparestartvalue != \"\" and selectInfo.compareendvalue != null and selectInfo.compareendvalue != \"\"' >AND shot_len between #{selectInfo.comparestartvalue} and #{selectInfo.compareendvalue}</if>"+
                "</if>" +
            "</if> "+
//            or
            "<if test='selectInfo.logic2 == 2'>" +
//            ip
            "<if test='selectInfo.bythreecondition == 1'>" +
            "<if test='selectInfo.comparecondition1 == 1 and selectInfo.comparevalue1 != null and selectInfo.comparevalue1 != \"\"'>OR pcrl01 <![CDATA[ > ]]> #{selectInfo.comparevalue1} </if> " +
            "<if test='selectInfo.comparecondition1 == 2 and selectInfo.comparevalue1 != null and selectInfo.comparevalue1 != \"\"'>OR pcrl01 <![CDATA[ < ]]> #{selectInfo.comparevalue1} </if> " +
            "<if test='selectInfo.comparecondition1 == 3 and selectInfo.comparestartvalue != null and selectInfo.comparestartvalue != \"\" and selectInfo.compareendvalue != null and selectInfo.compareendvalue != \"\"' >OR pcrl01 between #{selectInfo.comparestartvalue} and #{selectInfo.compareendvalue}</if>"+
            "</if>" +
//            hcn
            "<if test='selectInfo.bythreecondition == 2'>" +
            "<if test='selectInfo.comparecondition1 == 1 and selectInfo.comparevalue1 != null and selectInfo.comparevalue1 != \"\"'>OR density <![CDATA[ > ]]> #{selectInfo.comparevalue1} </if> " +
            "<if test='selectInfo.comparecondition1 == 2 and selectInfo.comparevalue1 != null and selectInfo.comparevalue1 != \"\"'>OR density <![CDATA[ < ]]> #{selectInfo.comparevalue1} </if> " +
            "<if test='selectInfo.comparecondition1 == 3 and selectInfo.comparestartvalue != null and selectInfo.comparestartvalue != \"\" and selectInfo.compareendvalue != null and selectInfo.compareendvalue != \"\"' >OR density between #{selectInfo.comparestartvalue} and #{selectInfo.compareendvalue}</if>"+
            "</if>" +
//            shotlen
            "<if test='selectInfo.bythreecondition == 3'>" +
            "<if test='selectInfo.comparecondition1 == 1 and selectInfo.comparevalue1 != null and selectInfo.comparevalue1 != \"\"'>OR shot_len <![CDATA[ > ]]> #{selectInfo.comparevalue1} </if> " +
            "<if test='selectInfo.comparecondition1 == 2 and selectInfo.comparevalue1 != null and selectInfo.comparevalue1 != \"\"'>OR shot_len <![CDATA[ < ]]> #{selectInfo.comparevalue1} </if> " +
            "<if test='selectInfo.comparecondition1 == 3 and selectInfo.comparestartvalue != null and selectInfo.comparestartvalue != \"\" and selectInfo.compareendvalue != null and selectInfo.compareendvalue != \"\"' >OR shot_len between #{selectInfo.comparestartvalue} and #{selectInfo.compareendvalue}</if>"+
            "</if>" +
            "</if> "+
//            GROUP 暂时未补全
            "<if test='selectInfo.logic3 == 1 and selectInfo.group != null and selectInfo.group != \"\" and selectInfo.group != 1'>AND user_group = #{selectInfo.group}</if> "+
            "<if test='selectInfo.logic3 == 2 and selectInfo.group != null and selectInfo.group != \"\" and selectInfo.group != 1'>OR user_group = #{selectInfo.group}</if> "+
            //            date
            "<if test='selectInfo.logic4 == 1'>" +
                "<if test='selectInfo.comparecondition2 == 1 and selectInfo.date0 != null and selectInfo.date0 != \"\"'>AND date_format(curr_time,'%y-%m-%d') <![CDATA[ > ]]> date_format(#{selectInfo.date0},'%y-%m-%d')</if> " +
                "<if test='selectInfo.comparecondition2 == 2 and selectInfo.date0 != null and selectInfo.date0 != \"\"'>AND date_format(curr_time,'%y-%m-%d')=date_format(#{selectInfo.date0},'%y-%m-%d')</if> " +
                "<if test='selectInfo.comparecondition2 == 3 and selectInfo.date0 != null and selectInfo.date0 != \"\"'>AND date_format(curr_time,'%y-%m-%d') <![CDATA[ < ]]> date_format(#{selectInfo.date0},'%y-%m-%d')</if> " +
                "<if test='selectInfo.comparecondition2 == 4 and selectInfo.date1 != null and selectInfo.date1 != \"\" and selectInfo.date2 != null and selectInfo.date2 != \"\"'>AND date_format(curr_time,'%y-%m-%d') between date_format(#{selectInfo.date1},'%y-%m-%d') and date_format(#{selectInfo.date2},'%y-%m-%d')</if> " +
            "</if> "+
            "<if test='selectInfo.logic4 == 2'>" +
                "<if test='selectInfo.comparecondition2 == 1 and selectInfo.date0 != null and selectInfo.date0 != \"\"'>OR date_format(curr_time,'%y-%m-%d') <![CDATA[ > ]]> date_format(#{selectInfo.date0},'%y-%m-%d')</if> " +
                "<if test='selectInfo.comparecondition2 == 2 and selectInfo.date0 != null and selectInfo.date0 != \"\"'>OR date_format(curr_time,'%y-%m-%d') = date_format(#{selectInfo.date0},'%y-%m-%d')</if> " +
                "<if test='selectInfo.comparecondition2 == 3 and selectInfo.date0 != null and selectInfo.date0 != \"\"'>OR date_format(curr_time,'%y-%m-%d') <![CDATA[ < ]]> date_format(#{selectInfo.date0},'%y-%m-%d')</if> " +
                "<if test='selectInfo.comparecondition2 == 4 and selectInfo.date1 != null and selectInfo.date1 != \"\" and selectInfo.date2 != null and selectInfo.date2 != \"\"'>OR date_format(curr_time,'%y-%m-%d') betweendate_format(#{selectInfo.date1},'%y-%m-%d') and date_format(#{selectInfo.date2},'%y-%m-%d')</if> " +
            "</if> "+
            "order by pcseast_tree_info.treeshot "+
            "</where> "+
            "</script>")
    public List<SelectValueByCondition> getselectInfo(@Param("selectInfo") SelectInfo selectInfo);

//    获取最新炮号
    @Select("SELECT treeshot FROM pcseast_tree_info order by treeid desc limit 1 ")
    public String getCurrentTreeShot();
    @Select("SELECT count(*) FROM pcseast_tree_info WHERE date_format(pcseast_tree_info.curr_time,'%y-%m-%d') = date_format(#{todayTime},'%y-%m-%d')")
    public String getTodayPortSum(@Param("todayTime") String todayTime);

    @Select("SELECT treeshot,shot_len,pcrl01,pcrl02,density,iv,mal_condition,curr_time FROM pcseast_tree_info order by ${orderFun} ${propFun}")
    Page<HashMap<String,Object>> getPcsinfoBypageid(Page<HashMap<String,Object>> page, @Param("pageId") int pageId, @Param("orderFun") String order,@Param("propFun") String prop);

    @Select("SELECT COUNT(*) FROM pcseast_tree_info")
    public Integer getPagesum();
}
