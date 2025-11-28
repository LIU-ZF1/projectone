package com.baiyun.test.service;

import com.baiyun.test.pojo.TaStIn;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TaStInService {

    List<TaStIn> list();

    void add(TaStIn taStIn);

    void update(TaStIn taStIn);

    void delete(Integer taskinfoid,String stepname);
}
