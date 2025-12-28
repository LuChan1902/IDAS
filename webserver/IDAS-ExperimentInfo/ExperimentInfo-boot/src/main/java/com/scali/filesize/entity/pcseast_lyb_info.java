package com.scali.filesize.entity;

import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * @Author:HE
 * @Date:Created in 20:49 2023/2/24
 * @Description:
 */
@Data
@ToString
@Accessors(chain = true)
public class pcseast_lyb_info {
    private int lybid;
    private int treeshot;
    private String username;
    private String comment;
    private String ip;
    @DateTimeFormat(pattern="yyyy-MM-dd hh:mm:ss")
    private String logindate;
    private int groupid;
    private int subStatus;
    private String subSummary;
    private String userGroup;
    private int enable;
    
}
