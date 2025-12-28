package com.scali.admin.converter;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.scali.admin.pojo.entity.SysDictItem;
import com.scali.admin.pojo.form.DictItemForm;
import com.scali.admin.pojo.vo.dict.DictItemPageVO;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;

/**
 * 字典数据项对象转换器
 *注解实现自动转换
 * @author haoxr
 * @date 2022/6/8
 */
@Mapper(componentModel = "spring")
public interface DictItemConverter {

    Page<DictItemPageVO> entity2Page(Page<SysDictItem> page);

    DictItemForm entity2Form(SysDictItem entity);

    @InheritInverseConfiguration(name="entity2Form")
    SysDictItem form2Entity(DictItemForm entity);
}
