package com.scali.filesize.entity;

import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * @Author:HE
 * @Date:Created in 17:04 2023/2/24
 * @Description:
 */
@Data
@ToString
@Accessors(chain = true)
public class SelectInfo {
    private String startport;
    private String endport;

    private String keyword;
    private String logic1;
//    三种条件
    private String bythreecondition;
    private String comparecondition1;
    private String comparevalue1;
    private String comparestartvalue;
    private String compareendvalue;
    private String logic2;
//    组别
    private String group;
    private String logic3;
//日期
    private String comparecondition2;
    @DateTimeFormat(pattern="yyyy-MM-dd hh:mm:ss")
    private String date0;
    @DateTimeFormat(pattern="yyyy-MM-dd hh:mm:ss")
    private String date1;
    @DateTimeFormat(pattern="yyyy-MM-dd hh:mm:ss")
    private String date2;
    private String logic4;
}
