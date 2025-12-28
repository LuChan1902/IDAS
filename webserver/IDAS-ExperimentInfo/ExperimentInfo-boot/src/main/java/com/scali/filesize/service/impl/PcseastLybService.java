package com.scali.filesize.service.impl;
import com.scali.filesize.entity.pcseast_lyb_info;
import com.scali.filesize.mapper.PcseastLybInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 12:05 2023/3/7
 * @Description:
 */
@Service
public class PcseastLybService {
    @Autowired
    private PcseastLybInfoMapper pcseastLybInfoMapper;
    public List<pcseast_lyb_info> getComment(int treeshot){
        return pcseastLybInfoMapper.getComment(treeshot);
    }
}
