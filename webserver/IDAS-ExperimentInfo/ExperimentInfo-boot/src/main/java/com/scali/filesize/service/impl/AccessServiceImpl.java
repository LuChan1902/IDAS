package com.scali.filesize.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.scali.filesize.mapper.AccessMapper;
import com.scali.filesize.service.AccessService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author:HE
 * @Date:Created in 17:20 2023/8/23
 * @Description:
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class AccessServiceImpl implements AccessService {
    private final AccessMapper accessMapper;
    @Override
    public Map<String, Object> getInPig() {
        List<HashMap<String, Object>> internalUsers = accessMapper.getInPig();
        Map<String, Object> res = new HashMap<>();
        for (HashMap<String, Object> user : internalUsers){
            res.put((String) user.get("dept"),user.get("user_sum"));
        }
        return res;
    }

    @Override
    public Map<String, Object> getExPig() {
        List<HashMap<String, Object>> internalUsers = accessMapper.getExPig();
        Map<String, Object> res = new HashMap<>();
        for (HashMap<String, Object> user : internalUsers){
            res.put((String) user.get("dept_shotname"),user.get("user_sum"));
        }
        return res;
    }

    @Override
    public List<Integer> getUserInfo() {
        List<Integer> res = new ArrayList<>();
        Integer in= accessMapper.getInuserSum();
        Integer ex = accessMapper.getExuserSum();
        res.add(in);
        res.add(ex);
        res.add(in+ex);
        return res;
    }

    @Override
    public List<HashMap<String,Integer>> getGateOnlineInfo() {
        return accessMapper.getGateInfo();
    }

    @Override
    public List<HashMap<String, Integer>> getCsOnlineInfo() {
        return accessMapper.getCSInfo();
    }

    @Override
    public Map<String, Integer> getCsPig() {
        List<HashMap<String, Integer>> internalUsers = accessMapper.getCSPigInfo();
        Map<String, Integer> res = new HashMap<>();
        for (HashMap<String, Integer> user : internalUsers){
            res.put(String.valueOf(user.get("nodeId")),user.get("userSum"));
        }
        return res;
    }
    @Override
    public Map<String, Integer> getGatePig() {
        List<HashMap<String, Integer>> internalUsers = accessMapper.getGatePigInfo();
        Map<String, Integer> res = new HashMap<>();
        for (HashMap<String, Integer> user : internalUsers){
            res.put(String.valueOf(user.get("nodeId")),user.get("userSum"));
        }
        return res;
    }

    @Override
    public List<HashMap<String, Integer>> getMdsOnlineInfo() {
        return accessMapper.getMdsInfo();
    }
}
