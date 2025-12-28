package com.scali.filesize.service.impl;

import com.scali.filesize.entity.SelectInfo;
import com.scali.filesize.entity.SelectValueByCondition;
import com.scali.filesize.entity.pcseast_tree;
import com.scali.filesize.mapper.PcseastTreeMapper;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class PcseastTreeService {
    @Autowired
    private PcseastTreeMapper pcseastTreeMapper;
    @Autowired
    private SqlSessionFactory sqlSessionFactory;
    public List<pcseast_tree> getPcsTreeAll() throws IOException {
        return pcseastTreeMapper.getPcsTreeAll();
//        List<pcseast_tree> pcseast_treeList = new ArrayList<>();
//        try (
//            SqlSession sqlSession = sqlSessionFactory.openSession();
//            Cursor<pcseast_tree> pcseast_trees = sqlSession.getMapper(pcseastTreeMapper.class).getPcsTreeAll();
//        ){
//          return pcseast_trees;
//        }
    }

    public pcseast_tree getPcsTreeTOP(){
        return pcseastTreeMapper.getPcsTreeTOP();
    }

    public pcseast_tree getPcseastreebyport(int treeshot) {
        return pcseastTreeMapper.getPcseastreeinfo(treeshot);
    }

    public String getdisrup_reason(int treeshot){
        return pcseastTreeMapper.getdisrup_reason(treeshot);
    }

    public int updateenable(int treeshot,String enable1){
        return pcseastTreeMapper.updateenable(treeshot,enable1);
    }

    public List<SelectValueByCondition> getinfoBymulticonditions(SelectInfo selectInfo){
        return pcseastTreeMapper.getselectInfo(selectInfo);
    }

    public String getCurrentTreeShot(){
        return pcseastTreeMapper.getCurrentTreeShot();
    }

    public String getTodayPortSum(String todayTime){
        return pcseastTreeMapper.getTodayPortSum(todayTime);
    }
}
