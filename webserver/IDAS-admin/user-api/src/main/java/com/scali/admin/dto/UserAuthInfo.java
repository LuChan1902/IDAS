package com.scali.admin.dto;

import lombok.Data;

import java.util.Set;

/**
 * 用户认证信息传输层对象
 * 调用接口时通过此种方式进行参数传递
 * @author haoxr
 * @date 2021/9/27
 */
@Data
public class UserAuthInfo {

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 用户密码
     */
    private String password;

    /**
     * 用户状态(1:正常;0:禁用)
     */
    private Integer status;

    /**
     * 用户角色编码集合 ["ROOT","ADMIN"]
     */
    private Set<String> roles;

    /**
     * 用户权限标识集合
     */
    private Set<String> perms;
//
    /**
     * 部门ID
     */
    private Long deptId;

    /*
    * 部门name
    * */
    private String deptName;

    /**
     * 数据权限范围
     */
    private Integer dataScope;

}
