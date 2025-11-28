package com.baiyun.test.mapper;

import com.baiyun.test.pojo.*;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TaStChMapper {

//4.2  按步骤显示学生信息  功能说明：不同步骤建立不同列表显示学生
    @Select("select tts.taskinfoid,stepname, stu_id, name, step_continue, stepno\n" +
            "from taskstatuschange tts,\n" +
            "     stuinfo su\n" +
            "where taskinfoid = (select taskinfoid from startflag where flag = 1)\n" +
            "and su.id=tts.stuinfoid\n" +
            "group by tts.taskinfoid, stepname, stu_id, name, step_continue,stepno;")
    List<TaStChDTO> getMission();

//    @Select("SELECT t.taskname, f.time, t.taskremark, AVG(s.steppercent) AS avgTaskProgress\n" +
//            "FROM taskstatuschange s\n" +
//            "JOIN startflag f ON s.taskinfoid = f.taskinfoid\n" +
//            "JOIN taskinfo t ON s.taskinfoid = t.id\n" +
//            "WHERE f.flag = 0 AND t.taskstatus = 0\n" +
//            "GROUP BY t.taskname, f.time, t.taskremark\n" +
//            "ORDER BY f.time ASC;")
//    List<TaStChDTO> getMission();

//4.3  按进度显示学生信息  功能说明：显示学生当前任务详情信息（抽屉窗口）
//    @Select("SELECT su.name, tts.stepname as tsname, tti.stepname as ttname,max(tts.steppercent) as TaskProgress\n" +
//            "FROM stuinfo su\n" +
//            "         JOIN taskstatuschange tts ON tts.stuinfoid = su.id\n" +
//            "         JOIN taskstepinfo tti ON tts.taskinfoid = tti.taskinfoid\n" +
//            "         JOIN startflag sf ON tts.taskinfoid = sf.taskinfoid\n" +
//            "WHERE sf.flag = 1\n" +
//            "GROUP BY su.name, tts.stepname, tti.stepname;")
//    List<TaStChDTO1> getProgress();

    @Select("SELECT stu.name, ti.taskname, tsc.stepname, MAX(tsc.steppercent) AS TaskProgress\n" +
            "FROM taskstepinfo tsi\n" +
            "JOIN taskinfo ti ON tsi.taskinfoid = ti.id\n" +
            "JOIN taskstatuschange tsc ON tsi.taskinfoid = tsc.taskinfoid\n" +
            "JOIN stuinfo stu ON tsc.stuinfoid = stu.id\n" +
            "JOIN startflag sf ON ti.id = sf.taskinfoid\n" +
            "WHERE sf.flag = 1\n" +
            "GROUP BY stu.name, ti.taskname, tsc.stepname\n" +
            "ORDER BY tsc.stepname DESC")
    List<TaStChDTO1> getProgress();

//4.4  显示全班总体进度 功能说明：显示全班学生当前任务进度
    @Select("select avg(最大步骤百分比) as avgClass\n" +
            "from (select max(steppercent) as 最大步骤百分比 from taskstatuschange group by stuinfoid) as a;")
    List<TaStChDTO2> getClassProgress();

//4.5 显示当前任务名称 功能说明：显示当前任务名称
    @Select("select stepname from taskstatuschange where taskinfoid = (select taskinfoid from startflag where flag = 1);")
    String getMissionName();

//5.2显示任务信息列表 功能说明：显示任务信息列表
    @Select("SELECT t.id,t.taskname, f.time, t.taskremark, AVG(s.steppercent) AS avgTaskProgress\n" +
            "FROM taskstatuschange s\n" +
            "JOIN startflag f ON s.taskinfoid = f.taskinfoid\n" +
            "JOIN taskinfo t ON s.taskinfoid = t.id\n" +
            "WHERE f.flag = 0 \n" +
            "GROUP BY t.id, t.taskname, f.time, t.taskremark\n" +
            "ORDER BY f.time ASC;")
    List<TaStChDTO3> getMissionList();

//5.3 显示任务信息列表 功能说明：查询任务信息
    @Select("SELECT\n" +
            "    s.stepname,\n" +
            "    s.time,\n" +
            "    t.taskremark,\n" +
            "    AVG(s.steppercent) AS avgTaskProgress\n" +
            "FROM\n" +
            "    taskstatuschange s\n" +
            "        JOIN\n" +
            "    taskinfo t ON s.taskinfoid = s.taskinfoid\n" +
            "        JOIN\n" +
            "    startflag f ON s.taskinfoid = f.taskinfoid\n" +
            "WHERE\n" +
            "        f.flag = 0\n" +
            "  AND t.taskstatus = 0\n" +
            "and s.id=#{id}\n" +
            "GROUP BY\n" +
            "    s.stepname,\n" +
            "    s.time,\n" +
            "    t.taskremark;")
    List<TaStChDTO3> getMissionListById(Integer id);

//5.4 任务对象的删除 功能说明：删除任务
    @Delete("DELETE from taskstatuschange where taskinfoid = #{id}")
    void deleteMission(Integer id);

//5.5 任务对象的批量删除 功能说明：批量删除任务
    void deleteMissions(List<Integer> ids);

//5.6 以往任务任务查询 功能说明：显示以往任务信息
    @Select("SELECT taskname, stuinfoid, stepname, time, steppercent, step_continue, taskremark, AVG(steppercent) as avgRate\n" +
            "FROM taskstatuschange\n" +
            "         JOIN taskinfo ON taskinfo.id=taskstatuschange.taskinfoid\n" +
            "WHERE taskinfoid = (SELECT #{taskinfoid} FROM startflag WHERE flag = 0 LIMIT 1)\n" +
            "GROUP BY taskname, stuinfoid, stepname, time,steppercent,step_continue, taskremark;")
    List<TaStChDTO14> getAverageRate(Integer taskinfoid);

    //5.7显示已完成学生名单列表 功能说明：显示已完成学生名单列表
    @Select("select name, stu_id, ip, port, step_continue\n" +
            "from stuinfo join taskstatuschange on stuinfo.id = taskstatuschange.stuinfoid\n" +
            "  and taskstatuschange.taskinfoid = (select #{taskinfoid} from startflag where flag = 0 LIMIT 1)\n" +
            "  and steppercent = 100\n" +
            "order by step_continue desc")

    List<TaStChDTO6> getFinishedStudentList(Integer taskinfoid);

    //5.8显示未完成学生名单列表 功能说明：显示未完成学生名单列表
    @Select("SELECT si.ip, si.PORT, si.name, si.stu_id, tsc.steppercent, tsc.stepname\n" +
            "FROM stuinfo si\n" +
            "JOIN taskstatuschange tsc ON si.id = tsc.stuinfoid\n" +
            "WHERE tsc.taskinfoid = (SELECT #{taskinfoid} FROM startflag WHERE flag = 0 LIMIT 1)\n" +
            "AND (tsc.stuinfoid, tsc.stepno) IN \n" +
            "    (SELECT stuinfoid, MAX(stepno) \n" +
            "     FROM taskstatuschange \n" +
            "     WHERE tsc.stuinfoid = stuinfoid \n" +
            "     GROUP BY stuinfoid)\n" +
            "AND tsc.steppercent < 100;")
    List<TaStChDTO7> getUnfinishedStudentList(Integer taskinfoid);

//7.3当前任务平均完成率 功能说明：显示当前任务平均完成率
    @Select("SELECT AVG(steppercent) as avgRate FROM taskstatuschange WHERE taskinfoid = (SELECT taskinfoid FROM startflag WHERE flag = 1)")
    Double getMissionRate();

//7.4停留时间柱状图 功能说明：显示学生停留时间柱状图
    @Select("SELECT stepname,AVG(step_continue) AS stepContinue FROM taskstatuschange\n" +
            "WHERE taskinfoid = (SELECT taskinfoid FROM startflag WHERE flag = 1)\n" +
            "GROUP BY stepname")
    List<TaStChDTO4> getStayTime();

//7.5显示实验步骤和步骤百分比 功能说明：显示实验步骤和步骤百分比
    @Select("SELECT stepname,steppercent FROM taskstepinfo WHERE taskinfoid = (SELECT taskinfoid FROM startflag WHERE flag = 1) ORDER BY stepname")
    List<TaStChDTO5> getContentPerStep();

//7.6显示已完成学生名单
@Select("select name, stu_id, ip, port, step_continue\n" +
        "from stuinfo,\n" +
        "     taskstatuschange\n" +
        "where stuinfo.id = taskstatuschange.stuinfoid\n" +
        "  and taskstatuschange.taskinfoid = (select taskinfoid from startflag where flag = 1)\n" +
        "  and steppercent = 100\n" +
        "order by step_continue desc")
    List<TaStChDTO6> getFinishedStudent();

//显示未完成学生名单
//    @Select("select name, stu_id, ip, port, steppercent,stepname\n" +
//            "from stuinfo,taskstatuschange\n" +
//            "where stuinfo.id = taskstatuschange.stuinfoid\n" +
//            "and taskstatuschange.taskinfoid = (select taskinfoid from startflag where flag = 1)\n" +
//            "and steppercent < 100\n")
//    List<TaStChDTO7> getUnfinishedStudent();

    @Select("SELECT si.ip, si.PORT, si.name, si.stu_id, tsc.steppercent, tsc.stepname\n" +
            "FROM stuinfo si\n" +
            "JOIN taskstatuschange tsc ON si.id = tsc.stuinfoid\n" +
            "WHERE tsc.taskinfoid = (SELECT taskinfoid FROM startflag WHERE flag = 1)\n" +
            "AND (tsc.stuinfoid, tsc.stepno) IN \n" +
            "    (SELECT stuinfoid, MAX(stepno) \n" +
            "     FROM taskstatuschange \n" +
            "     WHERE tsc.stuinfoid = stuinfoid \n" +
            "     GROUP BY stuinfoid)\n" +
            "AND tsc.steppercent < 100;")
    List<TaStChDTO7> getUnfinishedStudent();

//8.3显示总任务数 功能说明：显示总任务数
    @Select("select count(stepname) as allmission from taskstatuschange where steppercent <= 100 and taskinfoid =(select taskinfoid from startflag where flag = 1) and stuinfoid =#{stuinfoid}")
    Integer getAllMission(Integer stuinfoid);

//    显示已完成任务数 功能说明：显示已完成任务数
    @Select("select count(stepname) as finishedmission from taskstatuschange where steppercent = 100 and taskinfoid =(select taskinfoid from startflag where flag = 1) and stuinfoid =#{stuinfoid}")
    Integer getFinishedMission(Integer stuinfoid);

//8.4学生任务信息列表 功能说明：显示学生任务信息列表
//    @Select("select ttc.stepname,ti.taskremark,ttc.time,ttc.steppercent from taskstatuschange ttc,taskinfo ti where ttc.taskinfoid = ti.id and ttc.stuinfoid = #{stuinfoid}")
    @Select(" SELECT ti.id,ti.taskname, ti.taskremark, sf.time, SUM(tsc.steppercent) AS steppercent \n" +
            " FROM taskstatuschange tsc \n" +
            " JOIN taskinfo ti ON ti.id = tsc.taskinfoid \n" +
            " JOIN startflag sf ON sf.taskinfoid = tsc.taskinfoid\n" +
            " WHERE tsc.stuinfoid = #{stuinfoid}\n" +
            " GROUP BY ti.id, ti.taskname,ti.taskremark, sf.time;")
    List<TaStChDTO8> getStu(Integer stuinfoid);

//9任务详情页面
    @Select("select name,stu_id,stepname from stuinfo sf,taskstatuschange ttc where sf.id=ttc.stuinfoid and ttc.taskinfoid = (select taskinfoid from startflag where flag = 1) and ttc.stuinfoid = #{stuinfoid}")
    TaStChDTO9 stuPersonal(Integer stuinfoid);

    @Select("SELECT\n" +
            "    stuinfoid,\n" +
            "    mission,\n" +
            "    RANK() OVER (PARTITION BY stuinfoid ORDER BY mission DESC) AS classRank\n" +
            "FROM\n" +
            "    (SELECT\n" +
            "         stuinfoid,\n" +
            "         AVG(steppercent) AS mission\n" +
            "     FROM\n" +
            "         taskstatuschange\n" +
            "     WHERE\n" +
            "             stuinfoid = #{stuinfoid}\n" +
            "       AND taskinfoid = #{taskinfoid}\n" +
            "     GROUP BY\n" +
            "         stuinfoid) AS subquery;")
    TaStChDTO10 stuPersonal1(Integer stuinfoid, Integer taskinfoid);

//    @Select("SELECT\n" +
//            "    ts.stepname AS currentStep,\n" +
//            "    ttc.time,\n" +
//            "    ttc.step_continue\n" +
//            "FROM\n" +
//            "    taskstatuschange ttc\n" +
//            "        JOIN\n" +
//            "    taskstepinfo ts ON ttc.taskinfoid = ts.taskinfoid\n" +
//            "WHERE\n" +
//            "        ttc.taskinfoid = (SELECT ttc.taskinfoid FROM startflag WHERE flag = 1)\n" +
//            "  AND ts.stepno = (SELECT MAX(stepno) FROM taskstepinfo)\n" +
//            "  AND ttc.stuinfoid = #{stuinfoid}\n" +
//            "GROUP BY ts.stepname, ttc.step_continue, ttc.time;")
    @Select("SELECT tsc.stepname AS currentStep, tsc.time AS TIME, tsc.step_continue,ti.taskname\n" +
            "FROM taskstatuschange tsc\n" +
            "JOIN startflag sf ON tsc.taskinfoid = sf.taskinfoid\n" +
            "JOIN taskinfo ti ON ti.id =  tsc.taskinfoid\n" +
            "WHERE tsc.stuinfoid = #{stuinfoid} AND sf.taskinfoid = #{taskinfoid}\n" +
            "AND tsc.stepno = (SELECT MAX(stepno) FROM taskstatuschange WHERE stuinfoid = #{stuinfoid} AND taskinfoid = sf.taskinfoid)\n" +
            "GROUP BY tsc.stepname,tsc.time, tsc.step_continue, ti.taskname")
    TaStChDTO11 stuPersonal2(Integer stuinfoid, Integer taskinfoid);

//    @Select("select ts.stepname, step_continue\n" +
//            "from taskstatuschange ttc,\n" +
//            "     taskstepinfo ts\n" +
//            "where ttc.taskinfoid = (select ttc.taskinfoid from startflag where flag = 1)\n" +
//            "  and stuinfoid = #{stuinfoid}\n" +
//            "  and ttc.taskinfoid = ts.taskinfoid\n" +
//            "order by stepname, step_continue;")
    @Select("SELECT tsc.stepname, tsc.step_continue \n" +
            "FROM taskstatuschange tsc\n" +
            "WHERE tsc.stuinfoid = #{stuinfoid} AND tsc.taskinfoid = #{taskinfoid}\n" +
            "GROUP BY tsc.stepname,tsc.step_continue;")
    List<TaStChDTO12> stuPersonal3(Integer stuinfoid, Integer taskinfoid);

//    @Select("select ts.stepname, ttc.step_continue, ts.steporderstr, ts.steppercent\n" +
//            "from taskstatuschange ttc,\n" +
//            "     taskstepinfo ts\n" +
//            "where ttc.taskinfoid = (select ttc.taskinfoid from startflag where flag = 1)\n" +
//            "  and ttc.taskinfoid = ts.taskinfoid\n" +
//            "  and stuinfoid = #{stuinfoid}\n" +
//            "order by stepname, step_continue;")
    @Select("SELECT tsc.stepname, ti.steporderstr , tsc.steppercent , tsc.step_continue \n" +
            "FROM taskstatuschange tsc\n" +
            "JOIN taskstepinfo ti ON ti.stepno = tsc.stepno AND ti.taskinfoid = tsc.taskinfoid\n" +
            "WHERE tsc.stuinfoid = #{stuinfoid} AND tsc.taskinfoid = #{taskinfoid}\n" +
            "GROUP BY tsc.stepname,tsc.step_continue, ti.steporderstr , tsc.steppercent;")
    List<TaStChDTO13> stuPersonal4(Integer stuinfoid, Integer taskinfoid);

    @Insert("insert into taskstatuschange (stuinfoid, taskinfoid, stepno, stepname) values (#{stuinfoid}, #{taskinfoid}, #{stepno}, #{stepname})")
    void addMission(TaStCh taStCh);


}
