package com.scali.filesize.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * @Author:HE
 * @Date:Created in 17:33 2023/8/22
 * @Description:
 */
@Data
@ToString
@Accessors(chain = true)
public class ShotCoordinateDetails {
    @TableId(type= IdType.AUTO)
    private Integer id;
    private String coord;
    private Integer xdata;
    private Integer ydata;
    private Integer shotNum;
}
