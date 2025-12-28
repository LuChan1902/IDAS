package com.scali.filesize.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author:HE
 * @Date:Created in 10:25 2023/6/29
 * @Description:
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatabaseSelfdaqCampsizeinfo {
    @TableId(type= IdType.AUTO)
    private Integer id;
    private Integer camId;
    private Integer selfdaqId;
    private Float datasize;
}
