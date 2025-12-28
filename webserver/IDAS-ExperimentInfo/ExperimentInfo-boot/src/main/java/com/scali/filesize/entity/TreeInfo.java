package com.scali.filesize.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TreeInfo implements Serializable {
    private String r_idx;
    private String r1_idx;
    private String fieldName;
    private String fieldValue;
    private String treeshot;
}
