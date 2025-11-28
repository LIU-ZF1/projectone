package com.baiyun.test.service;

import com.baiyun.test.pojo.TaIn;
import com.baiyun.test.pojo.TaInDTO;

import java.util.List;

public interface TaInService {


    List<TaInDTO> getTaInList(TaIn taIn);

    void deleteTaInById(Integer id);

    void updateTaInById(TaIn id);

    void deleteTaInBa(List<Integer> ids);

    void clearTaInStatus(TaIn taIn);

    void updateTaInName(TaIn taIn);

    void updateTaInStatus(TaIn taIn);

    void addTaIn(TaIn taIn);

    List<TaInDTO> findTaInByName(String name);
}
