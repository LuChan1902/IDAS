package com.scali.filesize.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * @Author:HE
 * @Date:Created in 14:52 2023/5/10
 * @Description:
 */
@Data
@ToString
@Accessors(chain = true)
public class DatabaseCountByCampaignEast {
    @TableId(type= IdType.AUTO)
    private Integer id;
    private Integer campId;
    private double campSize;
    private Long  count;
    private Integer shot_count;
}
