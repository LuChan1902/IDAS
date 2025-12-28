package com.scali.auth.userdetails.user;

import cn.hutool.core.lang.Assert;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.scali.admin.api.UserFeignClient;
import com.scali.admin.dto.UserAuthInfo;
import com.scali.auth.enums.PasswordEncoderTypeEnum;
import com.scali.common.base.enums.StatusEnum;
import com.scali.common.base.exception.BizException;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.security.authentication.AccountExpiredException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import com.scali.common.base.result.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;

/**
 * 系统用户体系业务类
 *
 * @author <a href="mailto:xianrui0365@163.com">haoxr</a>
 */
@Service("sysUserDetailsService")
@Slf4j
@RequiredArgsConstructor
public class SysUserDetailsServiceImpl implements UserDetailsService {
    //    后续重写
    private final UserFeignClient userFeignClient;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{

        Result<UserAuthInfo> result = userFeignClient.getUserAuthInfo(username);

        UserAuthInfo userAuthInfo = null;
        Assert.isTrue(Result.isSuccess(result) && (userAuthInfo = result.getData()) != null,
                "The user does not exist!");

        if (!StatusEnum.ENABLE.getValue().equals(userAuthInfo.getStatus()) ) {
            throw new DisabledException("This account has been disabled!");
        }
        SysUserDetails userDetails = new SysUserDetails(userAuthInfo);
        return userDetails;
    }

}
