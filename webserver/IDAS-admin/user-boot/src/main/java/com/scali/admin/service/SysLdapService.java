package com.scali.admin.service;

import com.scali.admin.pojo.form.UserForm;

import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 16:28 2023/4/17
 * @Description:
 */
public interface SysLdapService {
    String getDnForUser(String username);

    List<UserForm> getLdapInfo(String dn);
}
