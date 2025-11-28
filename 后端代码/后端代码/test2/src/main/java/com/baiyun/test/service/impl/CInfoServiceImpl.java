package com.baiyun.test.service.impl;

import com.baiyun.test.mapper.CInfoMapper;
import com.baiyun.test.pojo.CInfo;
import com.baiyun.test.pojo.ClassDTO1;
import com.baiyun.test.pojo.ClassDto;
import com.baiyun.test.service.CInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CInfoServiceImpl implements CInfoService {
    @Autowired
    private CInfoMapper cInfoMapper;


    @Override
    public List<ClassDto> list() {
        return cInfoMapper.list();
    }

    @Override
    public List<CInfo> list1() {
        return cInfoMapper.list1();
    }

    @Override
    public void updateById(CInfo cInfo) {cInfoMapper.updateById(cInfo);}

    @Override
    public void removeById(Integer id) {
        cInfoMapper.removeById(id);
    }

    @Override
    public void save(CInfo cInfo) {
        cInfoMapper.save(cInfo);
    }

    @Override
    public List<ClassDTO1> list2(Integer classId) {
        return cInfoMapper.list2(classId);
    }




}
