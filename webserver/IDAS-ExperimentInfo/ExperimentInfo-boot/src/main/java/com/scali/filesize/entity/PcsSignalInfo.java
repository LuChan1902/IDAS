package com.scali.filesize.entity;

import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * @Author:HE
 * @Date:Created in 21:26 2023/4/25
 * @Description:
 */
@Data
@ToString
@Accessors(chain = true)
public class PcsSignalInfo {
    private String signame;
    private String memo;
    private String sigPos;
    private String sigunit;
    private String treename;
//    如果采用metadata库更新，这个参数格式不定，数据库的字段可以直接设置为text；
    private String createTime;
}
