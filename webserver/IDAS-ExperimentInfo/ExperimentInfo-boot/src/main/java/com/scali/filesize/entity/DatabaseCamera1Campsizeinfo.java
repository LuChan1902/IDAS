package com.scali.filesize.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author:HE
 * @Date:Created in 10:26 2023/6/29
 * @Description:
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatabaseCamera1Campsizeinfo {
    @TableId(type= IdType.AUTO)
    private Integer id;
    private Integer campId;
    private Integer camera1Id;
    private Float datasize;
}
