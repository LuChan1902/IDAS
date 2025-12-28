package com.scali.filesize.entity;

import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * @Author:HE
 * @Date:Created in 21:40 2023/4/25
 * @Description:
 */
@Data
@ToString
@Accessors(chain = true)
public class QueryInfo {
    private String name;
    private String idx;
}
