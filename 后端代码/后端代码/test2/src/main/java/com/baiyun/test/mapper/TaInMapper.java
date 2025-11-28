package com.baiyun.test.mapper;

import com.baiyun.test.pojo.TaIn;
import com.baiyun.test.pojo.TaInDTO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TaInMapper {

//10.2显示任务列表
    /*
     * 获取任务列表*/
    @Select("select id,taskname,taskremark,taskstatus from taskinfo")
    List<TaInDTO> getTaInList(TaIn taIn);

    /*
     * 根据id删除任务*/
    @Delete("delete from taskinfo where id = #{id}")
    void deleteTaInById(Integer id);

    /*
    * 根据id更新任务*/
    @Update("update taskinfo set taskremark = #{taskremark} where id = #{id}")
    void updateTaInById(TaIn taIn);

    /*
    * 批量删除任务*/
    void deleteTaInBa(List<Integer> ids);

    /*
    * 更新任务名称*/
    @Update("update taskinfo set taskname = #{taskname} where id = #{id}")
    void updateTaInName(TaIn taIn);

    /*
    清除任务状态*/
    @Update("update taskinfo set taskstatus = 0 where taskstatus = 1")
    void clearTaInStatus(TaIn taIn);

    /*
    更新任务状态*/
    @Update("update taskinfo set taskstatus = #{taskstatus} where id = #{id}")
    void updateTaInStatus(TaIn taIn);

//10.5
    /*
    * 新增任务*/
    @Insert("insert into taskinfo(taskname,taskremark) values(#{taskname},#{taskremark})")
    void addTaIn(TaIn taIn);

    @Select("select id,taskname,taskremark,taskstatus from taskinfo where taskname = #{name}")
    List<TaInDTO> findTaInByName(String name);
}
