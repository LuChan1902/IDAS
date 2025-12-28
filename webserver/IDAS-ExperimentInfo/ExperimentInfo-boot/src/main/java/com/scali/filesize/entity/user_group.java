package com.scali.filesize.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * @Author:HE
 * @Date:Created in 18:08 2023/2/26
 * @Description:
 */
@Data
@ToString
@Accessors(chain = true)
public class user_group {
    @JsonProperty(value = "id")
    private int groupid;
    @JsonProperty(value = "value")
    private String userGroup;
}
