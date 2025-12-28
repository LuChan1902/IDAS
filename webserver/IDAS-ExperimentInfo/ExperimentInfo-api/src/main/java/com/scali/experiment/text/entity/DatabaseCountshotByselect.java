package com.scali.experiment.text.entity;

import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * @Author:HE
 * @Date:Created in 14:05 2024/4/24
 * @Description:
 */
@Data
@ToString
@Accessors(chain = true)
public class DatabaseCountshotByselect {
    private int shotNum;
    private double shotSize;
}
