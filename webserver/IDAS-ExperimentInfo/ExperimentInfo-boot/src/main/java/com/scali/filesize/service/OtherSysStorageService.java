package com.scali.filesize.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.scali.filesize.entity.OtherSysStorageInfo;
import com.scali.filesize.entity.SelectCondition;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;

/**
 * @Author:HE
 * @Date:Created in 22:17 2023/6/27
 * @Description:
 */
public interface OtherSysStorageService extends IService<OtherSysStorageInfo> {
    public List<OtherSysStorageInfo> getCamera1Info();

    public List<OtherSysStorageInfo> getCamera2Info();

    public List<OtherSysStorageInfo> getselfDaqInfo();

    public List<OtherSysStorageInfo> getSelfInfo(Integer sysid);
    public List<List<String>> getselfDaqPoint(SelectCondition selectCondition);

    public List<HashMap<Integer,String>> getSelfdaqlist(Integer treeId);

    public Map<String, Object> getPigInfo();
}
