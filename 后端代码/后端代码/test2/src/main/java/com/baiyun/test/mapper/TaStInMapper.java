package com.baiyun.test.mapper;

import com.baiyun.test.pojo.TaStIn;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TaStInMapper {


    /*
     * 查询所有指令*/
    @Select("select id,taskinfoid, stepno, stepname,steporderstr, stepresultkeys, steppercent from taskstepinfo")
    List<TaStIn> list();

    /*
     * 添加指令*/
    @Insert("insert into taskstepinfo(taskinfoid, stepno, stepname, steporderstr,stepresultkeys,steppercent) values(#{taskinfoid}, #{stepno}, #{stepname}, #{steporderstr},#{stepresultkeys},#{steppercent})")
    void add(TaStIn taStIn);

    /*
     * 修改指令*/
    @Update("update taskstepinfo set stepname = #{stepname}, steporderstr = #{steporderstr}, stepresultkeys = #{stepresultkeys}, steppercent = #{steppercent} where taskinfoid = #{taskinfoid} and stepno = #{stepno}")
    void update(TaStIn taStIn);

    /*
     * 删除指令*/
    @Delete("delete from taskstepinfo where taskinfoid = #{taskinfoid} and stepname = #{stepname}")
    void delete(Integer taskinfoid, String stepname);
}
