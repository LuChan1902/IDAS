package com.scali.admin.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.read.builder.ExcelReaderBuilder;
import com.alibaba.excel.read.builder.ExcelReaderSheetBuilder;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.scali.admin.converter.UserConverter;
import com.scali.admin.dto.UserAuthInfo;
import com.scali.admin.listener.excel.UserImportListener;
import com.scali.admin.mapper.SysDeptMapper;
import com.scali.admin.mapper.SysUserMapper;
import com.scali.admin.pojo.bo.UserBO;
import com.scali.admin.pojo.bo.UserFormBO;
import com.scali.admin.pojo.dto.UserImportDTO;
import com.scali.admin.pojo.entity.SysUser;
import com.scali.admin.pojo.entity.SysUserRole;
import com.scali.admin.pojo.form.UserForm;
import com.scali.admin.pojo.query.UserPageQuery;
import com.scali.admin.pojo.vo.user.UserExportVO;
import com.scali.admin.pojo.vo.user.UserLoginVO;
import com.scali.admin.pojo.vo.user.UserVO;
import com.scali.admin.service.*;
import com.scali.common.base.constant.SystemConstants;
import com.scali.common.base.enums.GenderEnum;
import com.scali.common.base.enums.IBaseEnum;
import com.scali.common.security.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.compress.utils.Lists;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    private final PasswordEncoder passwordEncoder;
    private final SysUserRoleService userRoleService;
    private final UserImportListener userImportListener;
    private final UserConverter userConverter;
    private final SysMenuService menuService;
    private final SysRoleService roleService;

    private final SysLdapService sysLdapService;
    private final SysDeptMapper deptMapper;

    /**
     * 获取用户分页列表
     *
     * @param queryParams
     * @return
     */
    @Override
    public IPage<UserVO> listUserPages(UserPageQuery queryParams) {

        // 查询数据
        Page<UserBO> userBoPage = this.baseMapper.listUserPages(
                new Page<>(queryParams.getPageNum(),
                        queryParams.getPageSize()),
                queryParams
        );

        // 实体转换
        Page<UserVO> userVoPage = userConverter.bo2Vo(userBoPage);

        return userVoPage;
    }

    /**
     * 获取用户详情
     *
     * @param userId
     * @return
     */
    @Override
    public UserForm getUserFormData(Long userId) {
        UserFormBO userFormBO = this.baseMapper.getUserDetail(userId);
        // 实体转换po->form
        UserForm userForm = userConverter.bo2Form(userFormBO);
        return userForm;
    }

    /**
     * 新增用户
     *
     * @param userForm 用户表单对象
     * @return
     */
    @Override
    public boolean saveUser(UserForm userForm) {

        String username = userForm.getUsername();

        int count = this.count(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, username));
        Assert.isTrue(count == 0, "用户名已存在");

        // 实体转换 form->entity
        SysUser entity = userConverter.form2Entity(userForm);

        // 设置默认加密密码
        String defaultEncryptPwd = passwordEncoder.encode(SystemConstants.DEFAULT_USER_PASSWORD);
        entity.setPassword(defaultEncryptPwd);

        // 新增用户
        boolean result = this.save(entity);

        if (result) {
            // 保存用户角色
            userRoleService.saveUserRoles(entity.getId(), userForm.getRoleIds());
        }
        return result;
    }

    /**
     * 更新用户
     *
     * @param userId   用户ID
     * @param userForm 用户表单对象
     * @return
     */
    @Override
    @Transactional
    public boolean updateUser(Long userId, UserForm userForm) {

        String username = userForm.getUsername();

        int count = this.count(new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUsername, username)
                .ne(SysUser::getId, userId)
        );
        Assert.isTrue(count == 0, "用户名已存在");

        // form -> entity
        SysUser entity = userConverter.form2Entity(userForm);

        // 修改用户
        boolean result = this.updateById(entity);

        if (result) {
            // 保存用户角色
            userRoleService.saveUserRoles(entity.getId(), userForm.getRoleIds());
        }
        return result;
    }

    /**
     * 删除用户
     *
     * @param idsStr 用户ID，多个以英文逗号(,)分割
     * @return
     */
    @Override
    public boolean deleteUsers(String idsStr) {
        Assert.isTrue(StrUtil.isNotBlank(idsStr), "删除的用户数据为空");
        // 逻辑删除
        List<Long> ids = Arrays.asList(idsStr.split(",")).stream()
                .map(idStr -> Long.parseLong(idStr)).collect(Collectors.toList());
        boolean result = this.removeByIds(ids);
        return result;

    }

    /**
     * 修改用户密码
     *
     * @param userId   用户ID
     * @param password 用户密码
     * @return
     */
    @Override
    public boolean updatePassword(Long userId, String password) {
        String encryptedPassword = passwordEncoder.encode(password);
        boolean result = this.update(new LambdaUpdateWrapper<SysUser>()
                .eq(SysUser::getId, userId)
                .set(SysUser::getPassword, encryptedPassword)
        );

        return result;
    }

    /**
     * 根据用户名获取认证信息
     *
     * @param username
     * @return
     */
    @Override
    public UserAuthInfo getUserAuthInfo(String username) {
        UserAuthInfo userAuthInfo = this.baseMapper.getUserAuthInfo(username);
        Set<String> roles = userAuthInfo.getRoles();
        if (CollectionUtil.isNotEmpty(roles)) {
            Set<String> perms = menuService.listRolePerms(roles);
            userAuthInfo.setPerms(perms);
            // 获取最大范围的数据权限
            Integer dataScope = roleService.getMaximumDataScope(roles);
            userAuthInfo.setDataScope(dataScope);
        }
        return userAuthInfo;
    }


    /*
    *
    * ldap 用户信息
    *
    * */


    @Override
    public void saveLdapUserinfo(String username){
        String dn = sysLdapService.getDnForUser(username);
        List<String> userou = Arrays.asList(dn.split(","));
//        获取部门名称
        String deptName = null;
        for(String ou:userou){
            if (ou.contains("ou=D")){
                log.info("ou is matches = {}",ou);
                deptName = ou.split("=")[1];
            }
        }
        Long deptId = deptMapper.selectIdByName(deptName);
        UserForm userForm = sysLdapService.getLdapInfo(dn).get(0);
        userForm.setUsername(username);
        userForm.setDeptId(deptId);
        userForm.setStatus(1);
        userForm.setRoleIds(Arrays.asList(new Long(2)));
        userForm.setAvatar("https://s2.loli.net/2022/04/07/gw1L2Z5sPtS8GIl.gif");
        saveUser(userForm);
    }
    /**
     * 获取登录用户信息
     *
     * @return
     */
    @Override
    public UserLoginVO getLoginUserInfo() {
        SysUser user = this.getOne(new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUsername, SecurityUtils.getUsername())
                .select(
                        SysUser::getId,
                        SysUser::getUsername,
                        SysUser::getNickname,
                        SysUser::getAvatar
                )
        );
        if(user == null){
            saveLdapUserinfo(SecurityUtils.getUsername());
            user = this.getOne(new LambdaQueryWrapper<SysUser>()
                    .eq(SysUser::getUsername, SecurityUtils.getUsername())
                    .select(
                            SysUser::getId,
                            SysUser::getUsername,
                            SysUser::getNickname,
                            SysUser::getAvatar
                    )
            );
        }

        // entity->VO
        UserLoginVO userLoginVO = userConverter.entity2LoginUser(user);
        // 用户角色集合
//        Set<String> roles = SecurityUtils.getRoles();
        userLoginVO.setRoles(Collections.singleton("ROLE_ADMIN"));

        // 用户权限集合
//        Set<String> perms = (Set<String>) redisTemplate.opsForValue().get("AUTH:USER_PERMS:" + user.getId());
        userLoginVO.setPerms(null);

        return userLoginVO;
    }

}
