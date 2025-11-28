package com.baiyun.test.mapper;

import com.baiyun.test.pojo.TeIn;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface TeInMapper {
    /*
     * 根据用户名查询教师信息*/
    @Select("select * from teacherinfo where name = #{name}")
    TeIn getBynameAndPasswd(String name);

    /*
     * 添加教师信息*/
    @Insert("insert into teacherinfo (name, passwd, pictureurl) VALUES (#{name}, #{passwd}, #{pictureurl})")
    void insert(TeIn teIn);
}
