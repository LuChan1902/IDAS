package com.scali.filesize.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * @Author:HE
 * @Date:Created in 9:20 2023/4/27
 * @Description:
 */
@Data
@ToString
@Accessors(chain = true)
public class DatabaseCountByDay {
    @TableId(type= IdType.AUTO)
    private Integer id;

    private String dtime;
    private double dsize;
    private int count;
    private Integer shotCount;
}
