package com.scali.filesize.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @Author:HE
 * @Date:Created in 11:34 2023/6/25
 * @Description:
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatabaseDatastreamRealtimeEast1 implements Serializable {
    @TableId(type= IdType.AUTO)
    private Integer id;
    private Integer shotNum;
    private LocalDateTime ctime;
    private Float datastream;
}
