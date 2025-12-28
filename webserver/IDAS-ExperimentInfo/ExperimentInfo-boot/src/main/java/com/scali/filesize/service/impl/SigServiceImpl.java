package com.scali.filesize.service.impl;

import com.scali.filesize.entity.PcsSignalInfo;
import com.scali.filesize.entity.QueryInfo;
import com.scali.filesize.entity.Tree;
import com.scali.filesize.entity.TreeT;
import com.scali.filesize.mapper.PcsTreeInfoMapper;
import com.scali.filesize.mapper.SelectMapper;
import com.scali.filesize.service.SigService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class SigServiceImpl implements SigService {
    private final SelectMapper selectMapper;
    private final PcsTreeInfoMapper pcsTreeInfoMapper;

    // 查询ip地址
    @Override
    public List<HashMap<String, Object>> getServerIp() {
        return selectMapper.selectIp();
    }

    // 查询该ip地址下的树名
    @Override
    public List<HashMap<String, Object>> getTreeName(String serverIp) {
        List<HashMap<String, Object>> hashMaps = selectMapper.selectTree(serverIp);
        return hashMaps;
    }
    // 获取信号名
    @Override
    public List<String> getSignalName(String fieldName, String fieldValue) {
        if (fieldName == null || fieldValue == null) {
            fieldName = "1";
            fieldValue = "1";
        }
        return selectMapper.getSignalName(fieldName, fieldValue);
    }

    // 获取信号名
    @Override
    public String getSignalNameLimit(String fieldName, String fieldValue) {
        if (fieldName == null || fieldValue == null) {
            fieldName = "1";
            fieldValue = "1";
        }
        return selectMapper.getSignalNameLimit(fieldName, fieldValue);
    }

    @Override
    public List<String> getTreeName() {
        return selectMapper.getTreeName();
    }

    @Override
    public String getTreeShot() {
        return selectMapper.selectNewShot();
    }

    @Override
    public Tree getInfoFromPCSEast_Tree(String treeshot) {
        return selectMapper.getInfoFromPCSEast_Tree(treeshot);
    }

    @Override
    public List<TreeT> getTreeT() {
        return selectMapper.getTreeInfo();
    }

    @Override
    public List<PcsSignalInfo> getSignalInfo(QueryInfo queryInfo) {
        return selectMapper.getPcsSignal(queryInfo);
    }

    @Override
    public Integer getSignalNumber(String idx) {
        return pcsTreeInfoMapper.getSignalNumber(idx);
    }


    @Override
    public List<HashMap<String, Object>> getTreeLevelOne() {
        return selectMapper.getTreeLevelOne();
    }

    @Override
    public List<HashMap<String, Object>> getTreeLevelTwo(String r_idx) {
        return selectMapper.getTreeLevelTwo(r_idx);
    }

    @Override
    public List<HashMap<String, Object>> getTreeLevelThree(String r1_idx) {
        return selectMapper.getTreeLevelThree(r1_idx);
    }

    @Override
    public List<HashMap<String, Object>> getEastTreeLevelOne() {
        return selectMapper.getEastTreeLevelOne();
    }

    @Override
    public List<String> postServerIp() {
        return selectMapper.selectIps();
    }


    @Override
    public List<HashMap<String, Object>> getAllFieldOfServer() {
        return selectMapper.getAllFieldOfServer();
    }

    @Override
    public List<HashMap<String, Object>> getAllFieldOfTree() {
        return selectMapper.getAllFieldOfTree();
    }

    @Override
    public List<HashMap<String, Object>> getAllFieldOfSignalName(String fieldName, String fieldValue) {
        if (fieldName == null || fieldValue == null) {
            fieldName = "1";
            fieldValue = "1";
        }
        return selectMapper.getAllFieldOfSignalName(fieldName, fieldValue);
    }

    @Override
    public HashMap<String, Object> getAllFieldOfSignalNameLimit(String fieldName, String fieldValue) {
        if (fieldName == null || fieldValue == null) {
            fieldName = "1";
            fieldValue = "1";
        }
        return selectMapper.getAllFieldOfSignalNameLimit(fieldName, fieldValue);
    }
}
