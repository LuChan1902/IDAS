package com.scali.filesize.service;


import com.scali.filesize.entity.PcsSignalInfo;
import com.scali.filesize.entity.QueryInfo;
import com.scali.filesize.entity.Tree;
import com.scali.filesize.entity.TreeT;

import java.util.HashMap;
import java.util.List;

public interface SigService {
    List<HashMap<String, Object>> getServerIp();
    List<String> postServerIp();
    List<HashMap<String, Object>> getTreeName(String serverIp);
    List<HashMap<String, Object>> getTreeLevelOne();
    List<HashMap<String, Object>> getAllFieldOfServer();
    List<HashMap<String, Object>> getAllFieldOfTree();
    List<HashMap<String, Object>> getTreeLevelTwo(String r_idx);
    List<HashMap<String, Object>> getTreeLevelThree(String r1_idx);
    List<HashMap<String, Object>> getEastTreeLevelOne();
    List<HashMap<String, Object>> getAllFieldOfSignalName(String fieldName, String fieldValue);
    HashMap<String, Object> getAllFieldOfSignalNameLimit(String fieldName, String fieldValue);
    List<String> getSignalName(String fieldName, String fieldValue);
    String getSignalNameLimit(String fieldName, String fieldValue);
    List<String> getTreeName();
    String getTreeShot();
    Tree getInfoFromPCSEast_Tree(String treeshot);
    List<TreeT> getTreeT();

    List<PcsSignalInfo> getSignalInfo(QueryInfo queryInfo);

    Integer getSignalNumber(String idx);

}
