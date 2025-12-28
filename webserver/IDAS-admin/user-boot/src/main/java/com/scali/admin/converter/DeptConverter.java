package com.scali.admin.converter;

import com.scali.admin.pojo.entity.SysDept;
import com.scali.admin.pojo.form.DeptForm;
import com.scali.admin.pojo.vo.dept.DeptVO;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

/**
 * 部门对象转换器
 *
 * @author haoxr
 * @date 2022/7/29
 */
@Component
@Mapper(componentModel = "spring")
public interface DeptConverter {

    DeptForm entity2Form(SysDept entity);

    DeptVO entity2Vo(SysDept entity);

    SysDept form2Entity(DeptForm deptForm);

}