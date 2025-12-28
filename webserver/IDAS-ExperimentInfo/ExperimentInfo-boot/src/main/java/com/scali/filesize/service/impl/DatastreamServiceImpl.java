package com.scali.filesize.service.impl;

import com.scali.filesize.mapper.DatastreamMapper;
import com.scali.filesize.service.DatastreamService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 9:41 2023/7/12
 * @Description:
 */
@Service
@RequiredArgsConstructor
public class DatastreamServiceImpl implements DatastreamService {
    private final DatastreamMapper datastreamMapper;

    @Override
    public List<List<String>> getAllDatastream() {

/*
* 1. 从数据库中取三个列表值，
* 2. 分别对列表进行处理，如果某个中间时间节点无值就取0
* 3. 后续可以更正，sum=east+east1
* */
//        List<HashMap<String ,String>> sumDatastream = datastreamMapper.getSumdatastream();
//        List<HashMap<String ,String>> eastDatastream = datastreamMapper.getEastdatastream();
//        List<HashMap<String ,String>> east1Datastream = datastreamMapper.getEast1datastream();
        List<String> x = datastreamMapper.getSumTimeData();
//        List<String> ysum = datastreamMapper.getSumDatastream();
//        List<String> yeast = datastreamMapper.getEASTDatastream();
//        List<String> yeast1 = datastreamMapper.getEAST1Datastream();
        List<String> ysum = new ArrayList<>();
        List<String> yeast = new ArrayList<>();
        List<String> yeast1 = new ArrayList<>();
        List<List<String>> res = new ArrayList<>();
        for (String time : x){
            String sum = datastreamMapper.getSumdatastreamBytime(time);
            ysum.add(sum == null ? String.valueOf(0) :sum);
            String east = datastreamMapper.getEastdatastreamBytime(time);
            yeast.add(east == null ? String.valueOf(0) :east);
            String east1= datastreamMapper.getEast1datastreamBytime(time);
            yeast1.add(east1 == null ? String.valueOf(0) :east1);
        }
        res.add(x);
        res.add(ysum);
        res.add(yeast);
        res.add(yeast1);
        return res;
    }

    @Override
    public List<List<String>> getEastDatastream() {
        List<HashMap<String,String>> data = datastreamMapper.getEastDatastreamData();
        List<String> x = new ArrayList<>();
        List<String> y = new ArrayList<>();
        List<List<String>> res = new ArrayList<>();
        for(HashMap<String,String> s:data) {
            x.add(s.get("ctime"));
            y.add(s.get("datastream"));
        }
        res.add(x);
        res.add(y);
        return res;
    }

    @Override
    public List<List<String>> getOfftimeDatastream() {
        List<HashMap<String,String>> offlinestreamlist = datastreamMapper.getOfflinestream();
        List<String> x = new ArrayList<>();
        List<String> y = new ArrayList<>();
        List<List<String>> res = new ArrayList<>();
        for(HashMap<String,String> offtimestream : offlinestreamlist ){
            x.add(offtimestream.get("shot_num"));
            y.add(offtimestream.get("datastream"));
        }
        res.add(x);
        res.add(y);
        return res;
    }

    @Override
    public List<Float> getBarEASTInfo() {
        List<Float> res = new ArrayList<>();
        res.add(datastreamMapper.getEASTdatastream());
        res.add(datastreamMapper.getT1datastream());
        res.add(datastreamMapper.getT2datastream());
        res.add(datastreamMapper.getT3datastream());
        res.add(datastreamMapper.getT4datastream());
        res.add(datastreamMapper.getT5datastream());
        res.add(datastreamMapper.getT6datastream());
        res.add(datastreamMapper.getT7datastream());
        res.add(datastreamMapper.getT8datastream());
        return  res;
    }


}
