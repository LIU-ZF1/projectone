package com.baiyun.test.service.impl;

import com.baiyun.test.mapper.TaInMapper;
import com.baiyun.test.pojo.TaIn;
import com.baiyun.test.pojo.TaInDTO;
import com.baiyun.test.service.TaInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaInServiceImpl implements TaInService {
    @Autowired
    private TaInMapper taInMapper;


    @Override
    public List<TaInDTO> getTaInList(TaIn taIn) {
        return taInMapper.getTaInList(taIn);
    }

    @Override
    public void deleteTaInById(Integer id) {
        taInMapper.deleteTaInById(id);
    }

    @Override
    public void updateTaInById(TaIn taIn) {
        taInMapper.updateTaInById(taIn);
    }

    @Override
    public void deleteTaInBa(List<Integer> ids) {
        taInMapper.deleteTaInBa(ids);
    }

    @Override
    public void updateTaInName(TaIn taIn) {
        taInMapper.updateTaInName(taIn);
    }

    @Override
    public void updateTaInStatus(TaIn taIn) { taInMapper.updateTaInStatus(taIn); }

    @Override
    public void clearTaInStatus(TaIn taIn) { taInMapper.clearTaInStatus(taIn); }

    @Override
    public void addTaIn(TaIn taIn) {
        taInMapper.addTaIn(taIn);
    }

    @Override
    public List<TaInDTO> findTaInByName(String name) { return taInMapper.findTaInByName(name); }


}
