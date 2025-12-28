package com.scali.filesize.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.util.Date;

/**
 * @Author:HE
 * @Date:Created in 22:34 2024/1/21
 * @Description:
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatabaseStatisticsInfo {
    @TableId(type= IdType.AUTO)
    private Integer id;
    private Integer validShotSum;
    private Long signalRecordSum;
    private Integer mdsStorageTotal;
    private Integer selfdaqStorageTotal;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date ctime;
}
