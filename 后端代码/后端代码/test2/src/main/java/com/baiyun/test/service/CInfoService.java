package com.baiyun.test.service;

import com.baiyun.test.pojo.CInfo;
import com.baiyun.test.pojo.ClassDTO1;
import com.baiyun.test.pojo.ClassDto;

import java.util.List;

public interface CInfoService {


    List<ClassDto> list();

    List<CInfo> list1();

    void updateById(CInfo cInfo);
    
    void removeById(Integer id);

    void save(CInfo cInfo);

    List<ClassDTO1> list2(Integer classId);
}
