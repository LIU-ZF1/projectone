package com.baiyun.test.mapper;

import com.baiyun.test.pojo.Stu;
import com.baiyun.test.pojo.StuDTO;
import com.baiyun.test.pojo.StuDTO1;
import com.baiyun.test.pojo.StuDTO2;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StuMapper {
//    2.1页面描述  功能说明：展示学生姓名，学生学号，ip, 端口，连接状态，连接时间(可选)
    /*
     * 查询所有学生信息
     * @return*/
    @Select("SELECT DISTINCT stu.id, stu.name, stu.stuId, stu.ip, stu.port, stu.linkstatus, stu.classinfoid\n" +
            "FROM stuinfo stu\n" +
            "         JOIN classinfo cla ON stu.classinfoid = cla.class_id\n" +
            "         JOIN subjectinfo sub ON cla.class_id = sub.classinfoid\n" +
            "WHERE cla.class_id = #{classId};")
    List<Stu> list1();

//    2.2查询  功能说明：通过学生姓名或者学号搜索
    /*
     *根据学生id查询学生信息
     * */
    @Select("select * from stuinfo where stu_id = #{stuId}")
    Stu getById(String stuId);
    /*
     * 根据姓名查询学生信息*/
    @Select("select * from stuinfo where name = #{name}")
    Stu getByName(String name);

//    2.3新增  功能说明：添加学生对象
    /*
     * 添加学生信息*/
    @Insert("insert into stuinfo(stu_id,name,classinfoid,ip,port,linkstatus,pictureurl) values (#{stuId},#{name},#{classinfoid},#{ip},#{port},#{linkstatus},#{pictureurl})")
    void add(Stu stu);

//    2.4批量操作  功能说明：批量删除学生信息，修改选中若干学生对象
    /*
    * 批量删除学生信息*/
    void deleteStuBatch(List<Integer> ids);

//    2.5删除  功能说明：删除学生信息
    /*
     * 根据id删除学生信息*/
    @Delete("delete from stuinfo where id = #{id}")
    void delete(Integer id);

//    2.6修改  功能说明：修改学生信息，修改姓名，学号，ip，端口(实际上都可修改)
    /*
    * 修改学生信息
    * */
    void update(Stu stu);



//    3.2   功能说明：获取学号，学生姓名，平均完成率，平均成绩，排序方式为平均成绩降序
    /*
     * 显示学生信息*/
    @Select("SELECT stu_id, name, AVG(steppercent) as steppercent, AVG(toScores) as toScores\n" +
            "FROM taskstatuschange tsc\n" +
            "         JOIN stuinfo si ON tsc.stuinfoid = si.id\n" +
            "GROUP BY stu_id, name\n" +
            "ORDER BY toScores DESC;")
    List<StuDTO> getAll();

//    6.2显示学生任务李彪   功能说明：展示姓名，学号，ip，端口，当前步骤，任务进度条，并以任务进度百分比降序
@Select("SELECT\n" +
        "    stu.name,\n" +
        "    stu.stu_id,\n" +
        "    stu.ip,\n" +
        "    stu.port,\n" +
        "    ttc.stepname,\n" +
        "    MAX(ttc.steppercent) AS mission\n" +
        "FROM\n" +
        "    stuinfo stu\n" +
        "        JOIN\n" +
        "    taskstatuschange ttc ON stu.id = ttc.stuinfoid\n" +
        "        JOIN\n" +
        "    startflag sf ON ttc.taskinfoid = sf.taskinfoid\n" +
        "WHERE\n" +
        "        sf.flag = 1\n" +
        "  AND ttc.stepno = (SELECT MAX(stepno) FROM taskstatuschange WHERE stuinfoid = ttc.stuinfoid AND taskinfoid = ttc.taskinfoid)\n" +
        "GROUP BY\n" +
        "    stu.name,\n" +
        "    stu.stu_id,\n" +
        "    stu.ip,\n" +
        "    stu.port,\n" +
        "    ttc.stepname\n" +
        "ORDER BY\n" +
        "    mission DESC;")
    List<StuDTO1> currentList();

//8.5 学生个人信息显示
    @Select("SELECT name,stu_id,classname FROM stuinfo,classinfo WHERE stuinfo.id =#{id} and classinfoid = classinfo.id;")
    List<StuDTO2> getId(Integer id);
}
