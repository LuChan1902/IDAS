package com.scali.experiment.text.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * @Author:HE
 * @Date:Created in 22:19 2023/4/11
 * @Description:
 */
@Data
@ToString
@Accessors(chain = true)
public class DatabaseCountByShot {
    @TableId(type= IdType.AUTO)
    private Integer id;

    private int shotNum;
    private double shotSize;
    private Integer count;
}
