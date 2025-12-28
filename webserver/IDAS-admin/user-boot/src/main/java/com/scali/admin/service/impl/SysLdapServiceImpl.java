package com.scali.admin.service.impl;

import com.scali.admin.mapper.SysLdapMapper;
import com.scali.admin.pojo.form.UserForm;
import com.scali.admin.service.SysLdapService;
import com.scali.common.base.exception.BizException;
import com.scali.common.base.result.ResultCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ldap.core.ContextMapper;
import org.springframework.ldap.core.DirContextAdapter;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.filter.AndFilter;
import org.springframework.ldap.filter.EqualsFilter;
import org.springframework.ldap.support.LdapUtils;
import org.springframework.security.authentication.DisabledException;
import org.springframework.stereotype.Service;

import javax.naming.Name;
import javax.naming.directory.DirContext;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 15:53 2023/4/16
 * @Description:
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SysLdapServiceImpl implements SysLdapService {
    private final LdapTemplate ldapTemplate;

    @SuppressWarnings({"unused", "unchecked"})
    public String getDnForUser(String username) {
        //返回cn的值
        List<String> results = ldapTemplate.search("", "(&(objectclass=person)(uid=" + username + "))", new DnMapper());

        if (results.size() != 1) {
            if (results.size() == 0) {
                log.info("没有该用户！");
                throw new BizException(ResultCode.USER_NOT_EXIST);
            } else {
                log.info("有多个重复用户名！");
            }
            throw new RuntimeException("User not found or not unique");
        }
        log.info("用户名==={}", results);
        return results.get(0);
    }

    class DnMapper implements ContextMapper {
        @Override
        public String mapFromContext(Object ctx) {
            DirContextAdapter context = (DirContextAdapter) ctx;
            Name name = context.getDn();
            String dn = name.toString();
            return dn;
        }
    }

    @SuppressWarnings("unchecked")
    public List<UserForm> getLdapInfo(String dn) {
        AndFilter filter = new AndFilter();
        filter.and(new EqualsFilter("objectClass", "person"));
        DirContext ctx = null;
        try {
            List<UserForm> info = ldapTemplate.search(dn,filter.encode(),new SysLdapMapper());
            System.out.println(info);
            return info;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            LdapUtils.closeContext(ctx);
        }
       return null;
    }
}
