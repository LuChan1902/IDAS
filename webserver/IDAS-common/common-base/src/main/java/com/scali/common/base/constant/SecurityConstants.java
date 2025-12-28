package com.scali.common.base.constant;
/*
* 整合springsecurity使用
*
* */
public interface SecurityConstants {
    /**
     * 黑名单TOKEN Key前缀
     */
    String BLACKLIST_TOKEN_PREFIX = "AUTH:BLACKLIST_TOKEN:";

    /**
     * JWT存储权限前
     */
    String AUTHORITY_PREFIX = "ROLE_";

    /**
     * JWT存储权限属性
     */
    String JWT_AUTHORITIES_KEY = "authorities";


    String APP_API_PATTERN = "/*/app-api/**";

    /**
     * 黑名单token前缀
     */
    String TOKEN_BLACKLIST_PREFIX = "auth:token:blacklist:";

    /**
     * 客户端ID
     */
    String CLIENT_ID = "clientId";
    /**
     * 客户端模式
     */
    String CLIENT_CREDENTIALS = "client_credentials";
    /*
    用户信息
    */
    String DETAILS_USER = "user_info";

    String ADMIN_CLIENT_ID = "IDAS";
    String VERIFY_CODE_KEY_PREFIX="AUTH:VERIFY_CODE:";
}
