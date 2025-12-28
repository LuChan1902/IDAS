package com.scali.admin.controller;

import com.scali.admin.pojo.form.DeptForm;
import com.scali.admin.pojo.query.DeptQuery;
import com.scali.admin.pojo.vo.dept.DeptVO;
import com.scali.admin.service.SysDeptService;
import com.scali.common.base.result.*;
import com.scali.common.web.model.Option;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 部门控制器
 *
 * @author haoxr
 * @date 2020/11/6
 */
@Api(tags = "部门接口")
@RestController
@RequestMapping("/api/v1/dept")
//@RequiredArgsConstructor
public class SysDeptController {

    @Resource
    private SysDeptService deptService;

    @ApiOperation(value = "获取部门列表")
    @GetMapping
    public Result<List<DeptVO>> listDepartments(DeptQuery queryParams) {
        List<DeptVO> list = deptService.listDepartments(queryParams);
        return Result.success(list);
    }

    @ApiOperation(value = "获取部门下拉选项")
    @GetMapping("/options")
    public Result<List<Option>> listDeptOptions() {
        List<Option> list = deptService.listDeptOptions();
        return Result.success(list);
    }

    @ApiOperation(value = "获取部门详情")
    @GetMapping("/{deptId}/form")
    public Result<DeptForm> getDeptForm(
            @ApiParam("部门ID") @PathVariable Long deptId
    ) {
        DeptForm deptForm = deptService.getDeptForm(deptId);
        return Result.success(deptForm);
    }

    @ApiOperation(value = "新增部门")
    @PostMapping
    public Result saveDept(
           @RequestBody DeptForm formData
    ) {
        Long id = deptService.saveDept(formData);
        return Result.success(id);
    }

    @ApiOperation(value = "修改部门")
    @PutMapping(value = "/{deptId}")
    public Result updateDept(
            @PathVariable Long deptId,
            @RequestBody DeptForm formData
    ) {
        deptId = deptService.updateDept(deptId, formData);
        return Result.success(deptId);
    }

    @ApiOperation(value = "删除部门")
    @DeleteMapping("/{ids}")
    public Result deleteDepartments(
            @ApiParam("部门ID，多个以英文逗号(,)分割") @PathVariable("ids") String ids
    ) {
        boolean result = deptService.deleteByIds(ids);
        return Result.judge(result);
    }

}
