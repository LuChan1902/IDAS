package com.scali.filesize.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * @Author:HE
 * @Date:Created in 19:15 2024/3/25
 * @Description:
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document("resource")
public class Resource {
    private String LastBackup;
    private String SignalNum;
    private String idx;
    private String maxShot;
    private String shotNum;
    private String LastExtract;
    private String Size;
    private Long signalRecordSum;
}
