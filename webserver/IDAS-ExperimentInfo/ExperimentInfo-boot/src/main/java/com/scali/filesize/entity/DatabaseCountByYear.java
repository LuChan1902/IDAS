package com.scali.filesize.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * @Author:HE
 * @Date:Created in 12:38 2023/4/27
 * @Description:
 */
@Data
@ToString
@Accessors(chain = true)
public class DatabaseCountByYear {
    @TableId(type= IdType.AUTO)
    private Integer id;
    private String ytime;
    private double ysize;
    private int count;
    private String subtree;
    private int shotCount;
}
