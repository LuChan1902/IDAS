package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.DatabaseCountByCampaign;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 11:29 2023/5/10
 * @Description:
 */
@Mapper
public interface CountCampMapper extends BaseMapper<DatabaseCountByCampaign> {

    @Select("SELECT IFNULL(sum(fsize)/1073741824,0) as size,IFNULL(count(*),0) as count from database_east_info where shot between #{start} and #{end}")
    public HashMap<String,Object> getMetaFilesizeByCamp(@Param("start") Integer start , @Param("end") Integer end);

    @Select("SELECT IFNULL(sum(fsize)/1073741824,0) as size,IFNULL(count(*),0) as count from database_east1_info where shot between #{start} and #{end}")
    public HashMap<String,Object> getMeta1FilesizeByCamp(@Param("start") Integer start , @Param("end") Integer end);


    @Select("select camp_id,camp_size from database_count_by_campaign")
    public List<HashMap<String,String>> getpoint();

    @Select("select camp_id,camp_size from database_count_by_campaign_east")
    public List<HashMap<String,String>> getcameastpoint();

    @Select("select camp_id,camp_size from database_count_by_campaign_east1")
    public List<HashMap<String,String>> getcameast1point();
}
