package com.scali.filesize.service;

import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 9:40 2023/7/12
 * @Description:
 */
public interface DatastreamService {
    public List<List<String>> getAllDatastream();

    public List<List<String>> getEastDatastream();

    public List<List<String>> getOfftimeDatastream();
    /*
    * 柱状图east接口
    * */
    public List<Float> getBarEASTInfo();

}
