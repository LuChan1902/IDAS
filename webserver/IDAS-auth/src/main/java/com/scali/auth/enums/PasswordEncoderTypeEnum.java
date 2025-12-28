package com.scali.auth.enums;

import lombok.Getter;

/**
 * 密码编码类型枚举
 *对数据库中的内容按照下面格式进行加密。明文会报错
 * @author haoxr
 * @createTime 2021/6/5 17:57
 */

public enum PasswordEncoderTypeEnum {

    BCRYPT("{bcrypt}","BCRYPT加密"),
    NOOP("{noop}","无加密明文");

    @Getter
    private String prefix;

    PasswordEncoderTypeEnum(String prefix, String desc){
        this.prefix=prefix;
    }

}
