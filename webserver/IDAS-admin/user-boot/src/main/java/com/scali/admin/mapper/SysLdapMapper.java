package com.scali.admin.mapper;

import com.scali.admin.pojo.entity.SysUser;
import com.scali.admin.pojo.form.UserForm;
import org.springframework.ldap.core.AttributesMapper;

import javax.naming.NamingException;
import javax.naming.directory.Attributes;

/**
 * @Author:HE
 * @Date:Created in 16:53 2023/4/17
 * @Description:获取ldap中一部分数值
 */

public class SysLdapMapper implements AttributesMapper {
    @Override
    public Object mapFromAttributes(Attributes attrs) throws NamingException {
        UserForm user = new UserForm();
        if(attrs.get("cn") != null){
            user.setNickname( attrs.get("cn").get().toString());
        }
        if(attrs.get("mobile") != null){
            user.setMobile( attrs.get("mobile").get().toString());
        }
        if(attrs.get("mail") != null){
            user.setEmail( attrs.get("mail").get().toString());
        }
        return user;
    }
}
