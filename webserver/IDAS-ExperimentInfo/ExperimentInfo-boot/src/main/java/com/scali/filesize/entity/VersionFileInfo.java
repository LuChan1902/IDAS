package com.scali.filesize.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VersionFileInfo implements Serializable {
    private String version;
    private String verContent;
    private String fileName;
    private String fileBase64;
    private int fileID;
}
