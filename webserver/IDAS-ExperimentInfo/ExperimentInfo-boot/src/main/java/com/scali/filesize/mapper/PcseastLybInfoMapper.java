package com.scali.filesize.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.scali.filesize.entity.pcseast_lyb_info;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 11:59 2023/3/7
 * @Description:
 */
@DS("logbook")
@Mapper
public interface PcseastLybInfoMapper {
    @Select("SELECT username,comment,logindate FROM pcseast_lyb_info WHERE treeshot = #{treeshot}")
    public List<pcseast_lyb_info> getComment(@Param("treeshot") int treeshot);

    public void insertComment();
}

