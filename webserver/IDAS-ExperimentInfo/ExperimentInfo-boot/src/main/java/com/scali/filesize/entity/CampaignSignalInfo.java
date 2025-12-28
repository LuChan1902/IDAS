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
 * @Date:Created in 15:35 2023/4/20
 * @Description:
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CampaignSignalInfo {
    @TableId(type= IdType.AUTO)
    private Integer id;
    private String campName;
    private int camId;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startTime;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endTime;
    private int startShot;
    private int endShot;
    private int camShotSum;
    private String camNumber;
    private String comment;
    private Integer staId;

}
