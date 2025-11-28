package com.baiyun.test.service.impl;

import com.baiyun.test.mapper.StuMapper;
import com.baiyun.test.pojo.Stu;
import com.baiyun.test.pojo.StuDTO;
import com.baiyun.test.pojo.StuDTO1;
import com.baiyun.test.pojo.StuDTO2;
import com.baiyun.test.service.StuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StuServiceImpl implements StuService {
    @Autowired
    private StuMapper stuMapper;

    @Override
    public List<Stu> list1() {
        return stuMapper.list1();
    }

    @Override
    public void delete(Integer id) {
        stuMapper.delete(id);
    }

    @Override
    public Stu getById(String stuId) {
        stuMapper.getById(stuId);
        return stuMapper.getById(stuId);
    }

    @Override
    public void add(Stu stu) {
        stuMapper.add(stu);
    }

    @Override
    public Stu getByName(String name) {
        return stuMapper.getByName(name);
    }

    @Override
    public List<StuDTO> getAll() {
        return stuMapper.getAll();
    }

    @Override
    public void update(Stu stu) {
        stuMapper.update(stu);
    }

    @Override
    public void deleteStuBatch(List<Integer> ids) {
        stuMapper.deleteStuBatch(ids);
    }

    @Override
    public List<StuDTO1> currentList() {
        return stuMapper.currentList();
    }

    @Override
    public List<StuDTO2> getId(Integer id) {
        return stuMapper.getId(id);
    }


}
