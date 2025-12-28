package com.scali.filesize.controller;

import com.scali.common.base.result.Result;
import com.scali.filesize.entity.*;
import com.scali.filesize.service.CampService;
import com.scali.filesize.service.SigService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 11:44 2024/3/25
 * @Description:
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/info")
@Slf4j
public class SignalinfoController {
    private final SigService sigService;

    private final CampService campService;

    @PostMapping("/getStatic")
    public Result<Integer> getStatic(@RequestBody QueryInfo queryInfo) {
        return Result.success(sigService.getSignalNumber(queryInfo.getIdx()));
    }
    @PostMapping("/pig")
    public Result<HashMap<String, Long>> getSignaldashinfo(){
        return Result.success(campService.getSignalDashinfo());
    }
    @PostMapping("/getsigByid")
    public Result<List<PcsSignalInfo>> getTreeInfoById(@RequestBody QueryInfo queryInfo) {
        return Result.success(sigService.getSignalInfo(queryInfo));
    }
    @GetMapping("/getTreeT")
    public Result<List<TreeT>> getTreeT() {
        return Result.success(sigService.getTreeT());
    }


    // 查询ip地址
    // @Log("查询请求信号数据的ip地址")
    @GetMapping("/getServerIp")
    public Result<List<HashMap<String, Object>>>  getServerIp() {
        return Result.success(sigService.getServerIp());
    }
    //webmdsplus使用
    // 查询ip地址
    // @Log("查询请求信号数据的ip地址")
    @PostMapping("/serverIp")
    public Result<List<String>> postServerIp() {
        return Result.success(sigService.postServerIp());
    }
    // 查询该ip地址下的树名
    // @Log("请求树名")
    @PostMapping("/getTreeName")
    public Result<List<HashMap<String, Object>>> getTreeName(@RequestParam("serverIp") String serverIp) {
        return Result.success(sigService.getTreeName(serverIp));
    }
    //webmdsplus使用
    // 获取信号名称
    @PostMapping("/signalName")
    public Result<List<String>> getSignalName(@RequestBody TreeInfo info) {
        return Result.success(sigService.getSignalName(info.getFieldName(), info.getFieldValue()));
    }

    //webmdsplus使用
    // 获取第一层树的信息
    @PostMapping("/treeLevelOne")
    public Result<List<HashMap<String, Object>>> getTreeLevelOne() {
        return Result.success(sigService.getTreeLevelOne());
    }

    //webmdsplus使用
    // 获取第二层树的信息
    @PostMapping("/treeLevelTwo")
    public Result<List<HashMap<String, Object>>> getTreeLevelTwo(@RequestBody TreeInfo info) {
        return Result.success(sigService.getTreeLevelTwo(info.getR_idx()));
    }

    //webmdsplus使用
    // 获取第三层树的信息
    @PostMapping("/treeLevelThree")
    public Result<List<HashMap<String, Object>>> getTreeLevelThree(@RequestBody TreeInfo info) {
        return Result.success(sigService.getTreeLevelThree(info.getR1_idx()));
    }
    //webmdsplus使用
    // 获取第一层East树的信息
    @PostMapping("/eastTreeLevelOne")
    public Result<List<HashMap<String, Object>>> getEastTreeLevelOne() {
        return Result.success(sigService.getEastTreeLevelOne());
    }
    // 获得pcseast_tree树信息
    @PostMapping("/pcsEastTree")
    public Result<Tree> getInfoFromPCSEast_Tree(@RequestBody TreeInfo info) {
        return Result.success(sigService.getInfoFromPCSEast_Tree(info.getTreeshot()));
    }

    @PostMapping("/allFieldOfServer")
    public Result<List<HashMap<String, Object>>> getAllFieldOfServer() {
        return Result.success(sigService.getAllFieldOfServer());
    }
    @PostMapping("/allFieldOfTree")
    public Result<List<HashMap<String, Object>>> getAllFieldOfTree() {
        return Result.success(sigService.getAllFieldOfTree());
    }
    // 获取信号
    @PostMapping("/allFieldOfSignalName")
    public Result<List<HashMap<String, Object>>> getAllFieldOfSignalName(@RequestBody TreeInfo info) {
        return Result.success(sigService.getAllFieldOfSignalName(info.getFieldName(), info.getFieldValue()));
    }

    // 获取信号，受限
    @PostMapping("/allFieldOfSignalNameLimit")
    public Result<HashMap<String, Object>> getAllFieldOfSignalNameLimit(@RequestBody TreeInfo info) {
        return Result.success(sigService.getAllFieldOfSignalNameLimit(info.getFieldName(), info.getFieldValue()));
    }

    //webmdsplus使用
    // 获取所有树的名称
    @PostMapping("/treeName")
    public Result<List<String>> getAllTreeName() {
        return Result.success(sigService.getTreeName());
    }
    //webmdsplus使用
    // 获取最新炮号
    @PostMapping("/treeShot")
    public Result<String> getTreeShot() {
        return Result.success(sigService.getTreeShot());
    }



}
