package com.baiyun.test.service;

import com.baiyun.test.pojo.Stu;
import com.baiyun.test.pojo.StuDTO;
import com.baiyun.test.pojo.StuDTO1;
import com.baiyun.test.pojo.StuDTO2;

import java.util.List;

public interface StuService {

    List<Stu> list1();

    void delete(Integer id);

    Stu getById(String stuId);

    void add(Stu stu);

    Stu getByName(String name);

    List<StuDTO> getAll();

    void update(Stu stu);

    void deleteStuBatch(List<Integer> ids);

    List<StuDTO1> currentList();


    List<StuDTO2> getId(Integer id);
}
