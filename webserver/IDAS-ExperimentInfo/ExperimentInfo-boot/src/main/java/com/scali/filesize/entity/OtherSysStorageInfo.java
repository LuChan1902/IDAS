package com.scali.filesize.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @Author:HE
 * @Date:Created in 21:41 2023/6/27
 * @Description:
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OtherSysStorageInfo {
    @TableId(type= IdType.AUTO)
    private Integer id;
    private Integer selfdaqId;
    private String sysName;
    private String sysShotname;
    private String sysNet;
    private String sysOs;
    private String sysIp;
    private String sysAgreement;
    private String sysPath;
    private String sysUsername;
    private String sysDepartment;
    private String sysLeaderName;
    private String sysLeaderMail;
    private String sysLeaderMobile;
    private String sysStatus;
    private String sysComment;
    @TableField(exist = false)
    private float datasize;
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date ctime;
}
