package com.scali.admin.service;



import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.scali.admin.dto.UserAuthInfo;
import com.scali.admin.pojo.dto.UserImportDTO;
import com.scali.admin.pojo.entity.SysUser;
import com.scali.admin.pojo.form.UserForm;
import com.scali.admin.pojo.query.UserPageQuery;
import com.scali.admin.pojo.vo.user.UserExportVO;
import com.scali.admin.pojo.vo.user.UserLoginVO;
import com.scali.admin.pojo.vo.user.UserVO;

import java.io.IOException;
import java.util.List;

/**
 * 用户业务接口
 *
 * @author haoxr
 * @date 2022/1/14
 */
public interface SysUserService extends IService<SysUser> {

    /**
     * 用户分页列表
     *
     * @return
     */
    IPage<UserVO> listUserPages(UserPageQuery queryParams);


    /**
     * 获取用户详情
     *
     * @param userId
     * @return
     */
    UserForm getUserFormData(Long userId);


    /**
     * 新增用户
     *
     * @param userForm 用户表单对象
     * @return
     */
    boolean saveUser(UserForm userForm);

    /**
     * 修改用户
     *
     * @param userId   用户ID
     * @param userForm 用户表单对象
     * @return
     */
    boolean updateUser(Long userId, UserForm userForm);


    /**
     * 删除用户
     *
     * @param idsStr 用户ID，多个以英文逗号(,)分割
     * @return
     */
    boolean deleteUsers(String idsStr);


    /**
     * 修改用户密码
     *
     * @param userId   用户ID
     * @param password 用户密码
     * @return
     */
    boolean updatePassword(Long userId, String password);

    /**
     * 根据用户名获取认证信息
     *
     * @param username
     * @return
     */
    UserAuthInfo getUserAuthInfo(String username);



    /*
    *
    * ldap 用户信息
    *
    * */

    void saveLdapUserinfo(String username);

    /**
     * 获取登录用户信息
     *
     * @return
     */
    UserLoginVO getLoginUserInfo();
}
