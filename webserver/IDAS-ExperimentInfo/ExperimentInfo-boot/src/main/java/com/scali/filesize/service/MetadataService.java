package com.scali.filesize.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 19:19 2024/3/25
 * @Description:
 */
public interface MetadataService {
    public Long getSignalrecordSum();
/*
* pageId:分页id
* orderFun:排序元素，默认按照treeid排序，前端可能选择其他排序方式，比如按照放电时常shot_len等等
* propFun:排序方式，降序或升序，DESC/ASC
* */
    public List<HashMap<String,Object>> getShotinfolist(Integer pageId,String orderFun, String propFun);

    public Integer getPagesum();
}
