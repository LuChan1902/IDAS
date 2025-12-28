package com.scali.filesize.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author:HE
 * @Date:Created in 11:39 2023/6/25
 * @Description:
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatabaseDatastreamOffline {
    @TableId(type= IdType.AUTO)
    private Integer id;
    private Integer shotNum;
    private Float daqTime;
    private Float datastream;
}
