package com.baiyun.test.service.impl;

import com.baiyun.test.mapper.TaStInMapper;
import com.baiyun.test.pojo.TaStIn;
import com.baiyun.test.service.TaStInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaStInServiceImpl implements TaStInService {
    @Autowired
    private TaStInMapper taStInMapper;

    @Override
    public List<TaStIn> list() {
        return taStInMapper.list();
    }

    @Override
    public void add(TaStIn taStIn) {
        taStInMapper.add(taStIn);
    }

    @Override
    public void update(TaStIn taStIn) {
        taStInMapper.update(taStIn);
    }

    @Override
    public void delete(Integer taskinfoid,String stepname) {
        taStInMapper.delete(taskinfoid,stepname);
    }
}
