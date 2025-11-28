package com.baiyun.test.service.impl;

import com.baiyun.test.mapper.StFlMapper;
import com.baiyun.test.pojo.Startflag;
import com.baiyun.test.service.StFlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StFlServiceImpl implements StFlService {
    @Autowired
    private StFlMapper stFlMapper;

    @Override
    public void addFlag(Startflag startflag) { stFlMapper.addFlag(startflag); }

    @Override
    public List<Startflag> getFlag() {
        return stFlMapper.getFlag();
    }

    @Override
    public void clearFlag() { stFlMapper.clearFlag(); }

    @Override
    public void updateFlag(Startflag startflag) {
        stFlMapper.updateFlag(startflag);
    }
}
