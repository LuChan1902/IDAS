package com.scali.filesize.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.scali.filesize.entity.Resource;
import com.scali.filesize.mapper.PcseastTreeMapper;
import com.scali.filesize.repository.MetadataRepository;
import com.scali.filesize.service.MetadataService;
import lombok.RequiredArgsConstructor;
import org.redisson.misc.Hash;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * @Author:HE
 * @Date:Created in 19:20 2024/3/25
 * @Description:
 */
@Service
@RequiredArgsConstructor
public class MetadataServiceimpl implements MetadataService {
    private final MetadataRepository metadataRepository;
    private final MongoTemplate mongoTemplate;
    private final PcseastTreeMapper pcseastTreeMapper;
    @Override
    public Long getSignalrecordSum() {
        Resource result = metadataRepository.getSignalSum();

        return result.getSignalRecordSum();
    }

    @Override
    public List<HashMap<String, Object>> getShotinfolist(Integer pageId, String orderFun, String propFun) {
        //        MongoDB数据列表，后续还要添加logbook中的值
        /*
         * 先获取MySQL中的特定记录总数
         * 通过shot查询mongodb，因为mysql支持多种分页查询方式，相对来讲更加高效。
         * */
//        Page<HashMap<String,Object>> page = new Page<>(pageId, 100);
//        Page<HashMap<String,Object>> resultpage = pcseastTreeMapper.getPcsinfoBypageid(page, pageId); // 执行分页查询
//        List<HashMap<String,Object>> res = resultpage.getRecords();
//        for(HashMap<String,Object> mid : res){
//            Query query = new Query();
//            query.addCriteria(Criteria.where("shotId").is(mid.get("treeshot")));
//            query.fields().include("signal_num").exclude("_id");
//            List<HashMap> signalNum = mongoTemplate.find(query, HashMap.class, "hash_table");
//            for (HashMap signum : signalNum){
//                mid.putAll(signum);
//            }
//        }
        propFun = (Objects.equals(propFun, "descending"))?"DESC":"ASC";
        Page<HashMap<String, Object>> page = new Page<>(pageId, 100);
        Page<HashMap<String, Object>> resultPage = pcseastTreeMapper.getPcsinfoBypageid(page, pageId,orderFun,propFun); // 执行分页查询
        List<HashMap<String, Object>> res = resultPage.getRecords();

        List<Object> treeshots = new ArrayList<>();
        for (HashMap<String, Object> mid : res) {
            Object treeshot = mid.get("treeshot");
            treeshots.add(treeshot);
        }

        Query query = new Query();
        query.addCriteria(Criteria.where("shotId").in(treeshots));
        query.fields().include("shotId").include("signal_num").exclude("_id");
        List<HashMap> signalNum = mongoTemplate.find(query, HashMap.class, "hash_table");
        Map<Object,Object> signalNumMap = new HashMap<>();
        for (HashMap map : signalNum) {
            signalNumMap.put(map.get("shotId"), map.get("signal_num"));
        }
        for (HashMap<String, Object> mid : res) {
            mid.put("signal_num" , signalNumMap.get(mid.get("treeshot")));
        }
        return res;
    }

    @Override
    public Integer getPagesum() {
        return pcseastTreeMapper.getPagesum();
    }
}
