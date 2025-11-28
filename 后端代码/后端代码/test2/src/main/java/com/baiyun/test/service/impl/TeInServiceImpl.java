package com.baiyun.test.service.impl;

import com.baiyun.test.mapper.TeInMapper;
import com.baiyun.test.pojo.TeIn;
import com.baiyun.test.service.TeInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TeInServiceImpl implements TeInService {
    @Autowired
    private TeInMapper TeInMapper;

    @Override
    public void register(TeIn teIn) {
        TeInMapper.insert(teIn);
    }



    @Override
    public TeIn login(String name) {
        return TeInMapper.getBynameAndPasswd(name);
    }
}
