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
 * @Date:Created in 15:39 2024/1/11
 * @Description:
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CampaignShotinfo {
    @TableId(type= IdType.AUTO)
    private Integer id;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date dtime;
    private Integer shotcount;
}
