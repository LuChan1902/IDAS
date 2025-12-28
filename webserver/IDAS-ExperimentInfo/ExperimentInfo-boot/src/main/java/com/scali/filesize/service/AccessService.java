package com.scali.filesize.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author:HE
 * @Date:Created in 17:19 2023/8/23
 * @Description:
 */
public interface AccessService {
    public Map<String, Object> getInPig();
    public Map<String, Object> getExPig();

    public List<Integer> getUserInfo();

    public  List<HashMap<String,Integer>> getGateOnlineInfo();

    public  List<HashMap<String,Integer>> getCsOnlineInfo();

    public Map<String, Integer> getCsPig();
    public Map<String, Integer> getGatePig();

    public  List<HashMap<String,Integer>> getMdsOnlineInfo();
}
