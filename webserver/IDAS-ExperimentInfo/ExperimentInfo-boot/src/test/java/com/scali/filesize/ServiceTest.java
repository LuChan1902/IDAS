package com.scali.filesize;

import com.scali.filesize.entity.CampaignShotinfo;
import com.scali.filesize.entity.SelectCondition;
import com.scali.filesize.mapper.*;
import com.scali.filesize.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

/**
 * @Author:HE
 * @Date:Created in 22:36 2023/4/24
 * @Description:
 */

@SpringBootTest
public class ServiceTest {
    @Autowired
    private CountShotService countShotService;

    @Autowired
    private CampaignService campignService;
    @Autowired
    private EastFileMetadataMapper eastFileMetadataMapper;
    @Autowired
    private CountCampService countCampService;
    @Autowired
    private OtherStorageInfoMapper otherStorageInfoMapper;
    @Autowired
    private OtherSysStorageService otherSysStorageService;
    @Autowired
    private DatastreamMapper datastreamMapper;
    @Autowired
    private DatastreamService datastreamService;
    @Autowired
    private ShotCoordService coordService;
    @Autowired
    private AccessService accessService;
    @Autowired
    private StorageInfoMapper storageInfoMapper;
    @Autowired
    private StorageInfoService storageInfoService;

    @Autowired
    private CampaignshotinfoMapper campaignshotinfoMapper;
    @Autowired
    private SigService sigService;
    @Autowired
    private MetadataService service;
    @Autowired
    private SystatusMapper systatusMapper;
    @Test
    public void getstatus() {
        System.out.println(systatusMapper.getSystemstatusinfo());
    }
    @Test
    public void getmongotem() {
        System.out.println(service.getShotinfolist(1,"treeid","descending"));
    }
    @Test
    public void getpagesum() {
        System.out.println(service.getPagesum());
    }
    @Test
    public void getSigsum() {
        System.out.println(service.getSignalrecordSum());
    }
    @Test
    public void getShot() {
        System.out.println(sigService.getTreeShot());
    }
    @Test
    public void getShotinof() {
        if (campaignshotinfoMapper.getShotId("2024-01-12") == null){
            System.out.println("A");
        }else {
            System.out.println(campaignshotinfoMapper.getShotId("2024-01-12"));
        }
    }
    @Test
    public void storagelt() {
        System.out.println(storageInfoMapper.getStorageDashinfo());
    }
    @Test
    public void storagelist() {
        System.out.println(storageInfoService.getSummaryStorage(1));
    }
    @Test
    public void setAccessService() {
        System.out.println(accessService.getExPig());
    }
    @Test
    public void getSum() {
        System.out.println(accessService.getUserInfo());
    }
    @Test
    public void gecoord() {
        System.out.println(coordService.getCoord());
    }
    @Test
    public void getcharpig() {
        System.out.println(datastreamService.getBarEASTInfo());
    }
    @Test
    public void getCamerapig() {
        System.out.println(countShotService.getMDSpiginfo());
    }
    @Test
    public void timeLine() {
        System.out.println(campignService.getAllInfo());
    }
    @Test
    public void getOfftime() {
        System.out.println(datastreamMapper.getOfflinestream());
    }
    @Test
    public void getdata() {
        System.out.println(datastreamMapper.getSumdatastreamBytime("2023-07-12 11:08:34"));
    }
    @Test
    public void getCameraInfo() {
        System.out.println(otherStorageInfoMapper.getselfdaqInfo());
    }
    @Test
    public void getCountShot() {
        countShotService.insertCountByShot();
    }

    @Test
    public void getCountDay() {
        countShotService.insertCountByDay();
    }
    @Test
    public void getCountMonth() {
        countShotService.insertCountByMonth();
    }

    @Test
    public void getCountYear() {
        countShotService.insertCountByYear();
    }

    @Test
    public void getCampInfo() {
        System.out.println(campignService.getAllInfo());
    }
    @Test
    public void insertcam() {
        countCampService.insertCountByCamp();
    }

    @Test
    public void insertcamEast() {
        countCampService.insertEastCountByCamp();
    }

    @Test
    public void insertcamEast1() {
        countCampService.insertEast1CountByCamp();
    }

    @Test
    public void getCoordinate() throws ExecutionException, InterruptedException {
        SelectCondition selectCondition = new SelectCondition() ;
        selectCondition.setFunId(4);
        selectCondition.setSubId(0);
        System.out.println(countShotService.getCoordinate(selectCondition).get());
    }

    @Test
    public void getstatic() {
        SelectCondition selectCondition = new SelectCondition() ;
        selectCondition.setFunId(4);
        selectCondition.setSubId(0);

// year    {s_count=112739, f_count=4015719, size_sum=1,121.42}
// day     {s_count=106343, f_count=3992605, size_sum=1,111.72}
// shot    {s_count=112355, f_count=4038284, size_sum=1,121.82}
//        最新一轮数据为0
//        {s_count=106400, f_count=3164595, size_sum=855.36}
        System.out.println(countShotService.getStaticsInfo(selectCondition));
    }

}
