package com.scali.filesize.repository;

import com.scali.filesize.entity.Resource;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 19:14 2024/3/25
 * @Description:
 */
public interface MetadataRepository extends MongoRepository<Resource, String> {
    @Query(value = "{}", fields = "{ 'signalRecordSum': 1 }")
    public Resource getSignalSum();

//    @Query(value = "{}", fields = "{ 'shotId': 1, 'signal_num': 1 }", collection = "hash_table")
//    public List<HashMap<String,String>> getShotsignum();
}
