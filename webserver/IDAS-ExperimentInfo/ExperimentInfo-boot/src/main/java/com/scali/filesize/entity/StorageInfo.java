package com.scali.filesize.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @Author:HE
 * @Date:Created in 14:30 2023/12/28
 * @Description:
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StorageInfo {
    @TableId(type= IdType.AUTO)
    private Integer id;
    private String storageName;
    private String storageDesc;
    private String storageModel;
    private String storageIp;
    private String storageMount;
    private Integer sizeSum;
    private Double usedSum;
    private Double availSum;
    private Integer storageRate;
    private String storageType;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date ctime;
}
