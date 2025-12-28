package com.scali.filesize.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author:HE
 * @Date:Created in 16:46 2023/4/25
 * @Description:
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TreeT {
    private int treeIdx;
    private String treename;
    private int ipIdx;
    private String memo;
}
