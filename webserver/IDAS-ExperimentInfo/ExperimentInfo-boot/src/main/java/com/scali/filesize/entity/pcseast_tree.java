package com.scali.filesize.entity;

import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

@Data
@ToString
@Accessors(chain = true)
public class pcseast_tree {
    private int treeid;
    private String treeshot;
    private String pcrl01;
    private String pcrl02;
//    private float pcrl07;
//    private float pcrl08;
//    private float pcrl09;
//    private float pcrl10;
//    private float pcrl11;
//    private float pcrl12;
//    private float pcrl13;
    private String ip;
    private String density;

    private String shotLen;
    private String malCondition;
    private String shotSummary;
    private String iv;
    private String summaryName;
    private String shotType;
//    private String treepara4;
//    private String treepara5;
//    private String treepara6;
//    private String treepara7;
//    private String treepara8;
//    private String treepara9;
    @DateTimeFormat(pattern="yyyy-MM-dd hh:mm:ss")
    private String currTime;
//    private int enable;
//    private int disrupFlag;
//    private String disrupReason;

}
