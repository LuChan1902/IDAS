package com.scali.filesize.service.impl;

import com.scali.filesize.mapper.UserGroupMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 18:13 2023/2/26
 * @Description:
 */
@Service
public class UserGroupService {
    @Resource
    private UserGroupMapper userGroupMapper;

    public List<String> getUserGroupAll(){
        return userGroupMapper.getUserGroupAll();
    }
}
