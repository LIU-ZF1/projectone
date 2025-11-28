package com.baiyun.test.service;

import com.baiyun.test.pojo.TeIn;

public interface TeInService {
    void register(TeIn teIn);


    TeIn login(String name);
}
