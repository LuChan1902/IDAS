package com.scali.filesize.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scali.filesize.entity.StorageInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.data.mongodb.core.aggregation.ArrayOperators;

import java.util.HashMap;
import java.util.List;
import java.util.function.DoubleBinaryOperator;

/**
 * @Author:HE
 * @Date:Created in 14:34 2023/12/28
 * @Description:
 */
@Mapper
public interface StorageInfoMapper extends BaseMapper<StorageInfo> {
    @Select("SELECT sti.storage_type , si.storage_name, si.storage_desc,si.storage_model,si.storage_ip,si.storage_mount,si.size_sum,si.used_sum,si.avail_sum,si.storage_rate,si.ctime " +
            "FROM storage_info as si LEFT JOIN storage_type_info as sti ON sti.storage_type_id = si.storage_type_id")
    public List<StorageInfo> getStorageList();

    @Select("SELECT SUM(used_sum) as used , SUM(avail_sum) as avail FROM storage_type_info")
    public HashMap<String,Double> getSummaryStorage();
    @Select("SELECT used_sum as used, avail_sum as avail FROM storage_type_info WHERE storage_type_id = #{type_id}")
    public HashMap<String, Integer> getTypeListByid(@Param("type_id") Integer typeid);
    @Select("SELECT SUM(size_sum) as sum FROM storage_type_info")
    public HashMap<String,Object> getStorageSum();

    @Select("SELECT storage_type , used_sum FROM storage_type_info")
    public List<HashMap<String,Object>> getStorageTypeInfo();

    @Select("SELECT storage_name , used_sum, avail_sum FROM storage_info WHERE storage_type_id = #{type_id}")
    public List<HashMap<String,Object>> getStorageTypeList(@Param("type_id") Integer typeid);

    @Select("SELECT storage_type , used_sum, avail_sum FROM storage_type_info")
    public List<HashMap<String,Object>> getDashlist();

    @Select("SELECT storage_rate FROM storage_type_info")
    public List<Double> getStorageRateInfo();

    @Select("SELECT ROUND(SUM(size_sum)) as sum , ROUND(SUM(used_sum)) as used , ROUND(SUM(avail_sum)) as avail , ROUND(SUM(used_sum) / SUM(size_sum) * 100) as rate FROM storage_info")
    public HashMap<String, Double> getStorageDashinfo();
}
