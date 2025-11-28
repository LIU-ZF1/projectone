package com.baiyun.test.mapper;

import com.baiyun.test.pojo.Startflag;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface StFlMapper {

    @Insert("insert into startflag (taskinfoid, flag, time) VALUES (#{taskinfoid},#{flag},#{time})")
    void addFlag(Startflag startflag);

    @Update("update startflag set flag = 0 where flag = 1")
    void clearFlag();

    @Select("select * from startflag")
    List<Startflag> getFlag();

    @Update("update startflag set flag = #{flag},time = #{time} where taskinfoid = #{taskinfoid}")
    void updateFlag(Startflag startflag);
}
