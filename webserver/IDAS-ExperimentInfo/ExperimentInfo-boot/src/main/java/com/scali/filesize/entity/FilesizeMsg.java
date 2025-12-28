package com.scali.filesize.entity;

import cn.hutool.core.date.DateTime;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * @Author:HE
 * @Date:Created in 15:07 2023/6/19
 * @Description:
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FilesizeMsg {
    private Integer shotnum;
    private String subtree;
    private String filename;
    private Integer fsize;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date ftime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @JsonInclude(value = JsonInclude.Include.NON_NULL)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime ts_1;
}
