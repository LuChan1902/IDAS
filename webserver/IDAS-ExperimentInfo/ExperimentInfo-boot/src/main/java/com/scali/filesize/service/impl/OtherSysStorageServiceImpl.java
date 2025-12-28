package com.scali.filesize.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.scali.filesize.entity.OtherSysStorageInfo;
import com.scali.filesize.entity.SelectCondition;
import com.scali.filesize.mapper.OtherStorageInfoMapper;
import com.scali.filesize.service.OtherSysStorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author:HE
 * @Date:Created in 22:18 2023/6/27
 * @Description:
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class OtherSysStorageServiceImpl  extends ServiceImpl<OtherStorageInfoMapper, OtherSysStorageInfo> implements OtherSysStorageService {
    @Override
    public List<OtherSysStorageInfo> getCamera1Info() {
        return baseMapper.getCamera1Info();
    }

    @Override
    public List<OtherSysStorageInfo> getCamera2Info() {
        return baseMapper.getCamera2Info();
    }

    @Override
    public List<OtherSysStorageInfo> getselfDaqInfo() {
        return baseMapper.getselfdaqInfo();
    }

    @Override
    public List<OtherSysStorageInfo> getSelfInfo(Integer sysid) {

        switch (sysid){
            case 1:
                return baseMapper.getCamera1Info();
            case 2:
                return baseMapper.getCamera2Info();
            case 3:
                return baseMapper.getselfdaqInfo();
            default:
                return baseMapper.getselfdaqInfo();
        }
    }

    @Override
    public List<List<String>> getselfDaqPoint(SelectCondition selectCondition) {
        List<List<String>> result = new ArrayList<>();
        List<String> x = new ArrayList<>();
        List<String> y = new ArrayList<>();
        List<HashMap<String, String>> selfdaqlist = null;
        if(1 == selectCondition.getFunId()){
            switch (selectCondition.getTreeId()){
                case 1:
                    if(null == selectCondition.getSubtreeId()|| 0 == selectCondition.getSubtreeId())
                        selfdaqlist = baseMapper.getcamera1DayPoint();
                    else{
                        selfdaqlist = baseMapper.getcamera1DayPointById(selectCondition.getSubtreeId());
                    }
                    break;
                case 2:
                    if(null == selectCondition.getSubtreeId()|| 0 == selectCondition.getSubtreeId())
                        selfdaqlist = baseMapper.getcamera2DayPoint();
                    else{
                        selfdaqlist = baseMapper.getcamera2DayPointById(selectCondition.getSubtreeId());
                    }
                    break;
                case 3:
                    if(null == selectCondition.getSubtreeId()|| 0 == selectCondition.getSubtreeId())
                        selfdaqlist = baseMapper.getselfdaqDayPoint();
                    else{
                        selfdaqlist = baseMapper.getselfdaqDayPointById(selectCondition.getSubtreeId());
                    }
                    break;
                default:
                    if(null == selectCondition.getSubtreeId()|| 0 == selectCondition.getSubtreeId())
                        selfdaqlist = baseMapper.getcamera1DayPoint();
                    else{
                        selfdaqlist = baseMapper.getcamera1DayPointById(selectCondition.getSubtreeId());
                    }
                    break;
            }
            assert selfdaqlist != null;
            for (HashMap<String,String> map:selfdaqlist){
                x.add(map.get("ctime"));
                y.add(map.get("datasize"));
            }
        } else if (2 == selectCondition.getFunId()) {
            switch (selectCondition.getTreeId()){
                case 1:
                    if(null == selectCondition.getSubtreeId() || 0 == selectCondition.getSubtreeId())
                        selfdaqlist = baseMapper.getcamera1CampPoint();
                    else{
                        selfdaqlist = baseMapper.getcamera1CampPointById(selectCondition.getSubtreeId());
                    }
                    break;
                case 2:
                    if(null == selectCondition.getSubtreeId() || 0 == selectCondition.getSubtreeId())
                        selfdaqlist = baseMapper.getcamera2CampPoint();
                    else{
                        selfdaqlist = baseMapper.getcamera2CampPointById(selectCondition.getSubtreeId());
                    }
                    break;
                case 3:
                    if(null == selectCondition.getSubtreeId()|| 0 == selectCondition.getSubtreeId())
                        selfdaqlist = baseMapper.getselfdaqCampPoint();
                    else{
                        selfdaqlist = baseMapper.getselfdaqCampPointById(selectCondition.getSubtreeId());
                    }
                    break;
                default:
                    if(null == selectCondition.getSubtreeId()|| 0 == selectCondition.getSubtreeId())
                        selfdaqlist = baseMapper.getcamera1CampPoint();
                    else{
                        selfdaqlist = baseMapper.getcamera1CampPointById(selectCondition.getSubtreeId());
                    }
                    break;
            }
            assert selfdaqlist != null;
            for (HashMap<String,String> map:selfdaqlist){
                x.add(map.get("camp_id"));
                y.add(map.get("datasize"));
            }
        }
        result.add(x);
        result.add(y);
        return result;
    }

    @Override
    public List<HashMap<Integer, String>> getSelfdaqlist(Integer treeId) {
        switch (treeId){
            case 1:
                return baseMapper.getCamera1list();
            case 2:
                return baseMapper.getCamera2list();
            case 3:
                return baseMapper.getSelfdaqlist();
            default:
                return baseMapper.getCamera1list();
        }
    }

    @Override
    public Map<String, Object> getPigInfo() {
        List<HashMap<String, Object>> camera1 = baseMapper.getCamera1PigInfo();
        List<HashMap<String, Object>> camera2 = baseMapper.getCamera2PigInfo();
        List<HashMap<String, Object>> selfdaq = baseMapper.getSelfdaqPigInfo();
        Map<String, Object> res = new HashMap<>();
        for (HashMap<String, Object> c1:camera1 ){
            res.put((String) c1.get("sys_shotname"),c1.get("datasize"));
        }
        for (HashMap<String, Object> c2:camera2 ){
            res.put((String) c2.get("sys_shotname"),c2.get("datasize"));
        }
        for (HashMap<String, Object> sd:selfdaq ){
            res.put((String) sd.get("sys_shotname"),sd.get("datasize"));
        }
        return res;
    }
}
