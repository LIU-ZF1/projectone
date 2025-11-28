package com.baiyun.test.controller;

import com.baiyun.test.pojo.*;
import com.baiyun.test.service.TaStChService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/mission")
public class TaStChController {
    @Autowired
    private TaStChService taStChService;
//4.2
    /*
    * 按步骤显示学生信息
    * 页面展示*/
    @GetMapping("/getMission")
    public Result getMission() {
        log.info("按步骤显示学生信息");
        List<TaStChDTO> TaStChList = taStChService.getMission();
        return Result.success(TaStChList);
    }


//4.3
    /*
    * 当前任务进度中学生列表查看按钮*/
    @GetMapping("/getProgress")
    public Result getProgress() {
        log.info("当前任务进度中学生列表查看按钮");
        List<TaStChDTO1> TaStChList = taStChService.getProgress();
        return Result.success(TaStChList);
    }


//4.4
    /*
    * 任务进度显示*/
    @GetMapping("/getClassProgress")
    public Result getClassProgress() {
        log.info("全班任务进度显示");
        List<TaStChDTO2> TaStChList = taStChService.getClassProgress();
        return Result.success(TaStChList);
    }


//4.5
    /*
    * 任务名称显示*/
    @GetMapping("/getMissionName")
    public Result getMissionName() {
        log.info("任务名称显示");
        String missionName = taStChService.getMissionName();
        return Result.success(missionName);
    }


//5.2
    /*
    * 显示任务信息列表*/
    @GetMapping("/getMissionList")
    public Result getMissionList() {
        log.info("显示任务信息列表");
        List<TaStChDTO3> TaStChList = taStChService.getMissionList();
        return Result.success(TaStChList);
    }


//5.3
    /*
    * 查询任务列表*/
    @GetMapping("/getMissionListById/{id}")
    public Result getMissionListById(@PathVariable Integer id) {
        log.info("查询任务列表");
        List<TaStChDTO3> TaStChList = taStChService.getMissionListById(id);
        return Result.success(TaStChList);
    }



//5.4
    /*
    * 任务对象的删除*/
    @DeleteMapping("/deleteMission/{id}")
    public Result deleteMission(@PathVariable Integer id) {
        log.info("任务对象的删除");
        taStChService.deleteMission(id);
        return Result.success();
    }


//5.5
    /*
    * 批量删除任务对象*/
    @DeleteMapping("/deleteMissions/{ids}")
    public Result deleteMissions(@PathVariable List<Integer> ids) {
        log.info("批量删除任务对象");
        taStChService.deleteMissions(ids);
        return Result.success();
    }


//5.6
    /*
    * 以往任务查询*/
    @GetMapping("/getAverageRate/{taskinfoid}")
    public Result getAverageRate(@PathVariable Integer taskinfoid) {
        log.info("以往任务平均完成率");
        List<TaStChDTO14> averageRate = taStChService.getAverageRate(taskinfoid);
        return Result.success(averageRate);
    }


//5.7
    /*
    * 已完成学生列表*/
    @GetMapping("/getFinishedStudentList/{taskinfoid}")
    public Result getFinishedStudentList(@PathVariable Integer taskinfoid) {
        log.info("已完成学生列表");
        List<TaStChDTO6> finishedStudentList = taStChService.getFinishedStudentList(taskinfoid);
        return Result.success(finishedStudentList);
    }


//5.8
    /*
    * 未完成学生列表*/
    @GetMapping("/getUnfinishedStudentList/{taskinfoid}")
    public Result getUnfinishedStudentList(@PathVariable Integer taskinfoid) {
        log.info("未完成学生列表");
        List<TaStChDTO7> unfinishedStudentList = taStChService.getUnfinishedStudentList(taskinfoid);
        return Result.success(unfinishedStudentList);
    }


//7.3
    /*
    * 当前任务平均完成率*/
    @GetMapping("/getMissionRate")
    public Result getMissionRate() {
        log.info("当前任务平均完成率");
        Double missionRate = taStChService.getMissionRate();
        return Result.success(missionRate);
    }


//7.4
    /*
    * 步骤停留时间柱状图*/
    @GetMapping("/getStayTime")
    public Result getStayTime() {
        log.info("步骤停留时间柱状图");
        List<TaStChDTO4> stayTimeList = taStChService.getStayTime();
        return Result.success(stayTimeList);
    }


//7.5
    /*
    * 步骤内容*/
    @GetMapping("/getContentPerStep")
    public Result getContentPerStep() {
        log.info("步骤内容");
        List<TaStChDTO5> contentPerStepList = taStChService.getContentPerStep();
        return Result.success(contentPerStepList);
    }


//7.6
    /*
    * 已完成学生列表*/
    @GetMapping("/getFinishedStudent")
    public Result getFinishedStudent() {
        log.info("已完成学生列表");
        List<TaStChDTO6> finishedStudentList = taStChService.getFinishedStudent();
        return Result.success(finishedStudentList);
    }

    /*
    * 未完成学生列表*/
    @GetMapping("/getUnfinishedStudent")
    public Result getUnfinishedStudent() {
        log.info("未完成学生列表");
        List<TaStChDTO7> unfinishedStudentList = taStChService.getUnfinishedStudent();
        return Result.success(unfinishedStudentList);
    }


//8.3
    /*
    * 总任务个数*/
    @GetMapping("/getAllMission/{stuinfoid}")
    public Result getAllMission(@PathVariable Integer stuinfoid) {
        log.info("总任务个数");
        Integer allMission = taStChService.getAllMission(stuinfoid);
        return Result.success(allMission);
    }


//8.3
    /*
    * 已完成任务个数*/
    @GetMapping("/getFinishedMission/{stuinfoid}")
    public Result getFinishedMission(@PathVariable Integer stuinfoid) {
        log.info("已完成任务个数");
        Integer finishedMission = taStChService.getFinishedMission(stuinfoid);
        return Result.success(finishedMission);
    }


//8.4
    /*
    * 学生个人任务列表*/
    @GetMapping("/getStu/{stuinfoid}")
    public Result getStu(@PathVariable Integer stuinfoid) {
        log.info("学生个人任务列表");
        List<TaStChDTO8> stuList = taStChService.getStu(stuinfoid);
        return Result.success(stuList);
    }

//9学生个人任务完成页
    /*
    * 9.1学生个人任务完成页-任务详情*/
    @GetMapping("/stuPersonal/{stuinfoid}")
    public Result stuPersonal(@PathVariable Integer stuinfoid) {
        log.info("学生个人任务完成页-任务详情");
        TaStChDTO9 stuPersonal = taStChService.stuPersonal(stuinfoid);
        return Result.success(stuPersonal);
    }

    @GetMapping("/stuPersonal1/{stuinfoid}/{taskinfoid}")
    public Result stuPersonal1(@PathVariable Integer stuinfoid, @PathVariable Integer taskinfoid) {
        log.info("学生个人任务完成页-任务详情");
        TaStChDTO10 stuPersonal1 = taStChService.stuPersonal1(stuinfoid,taskinfoid);
        return Result.success(stuPersonal1);
    }

    @GetMapping("/stuPersonal2/{stuinfoid}/{taskinfoid}")
    public Result stuPersonal2(@PathVariable Integer stuinfoid, @PathVariable Integer taskinfoid) {
        log.info("学生个人任务完成页-任务详情");
        TaStChDTO11 stuPersonal2 = taStChService.stuPersonal2(stuinfoid,taskinfoid);
        return Result.success(stuPersonal2);
    }

    @GetMapping("/stuPersonal3/{stuinfoid}/{taskinfoid}")
    public Result stuPersonal3(@PathVariable Integer stuinfoid, @PathVariable Integer taskinfoid) {
        log.info("学生个人任务完成页-任务详情");
        List<TaStChDTO12> stuPersonal3 = taStChService.stuPersonal3(stuinfoid,taskinfoid);
        return Result.success(stuPersonal3);
    }

    @GetMapping("/stuPersonal4/{stuinfoid}/{taskinfoid}")
    public Result stuPersonal4(@PathVariable Integer stuinfoid, @PathVariable Integer taskinfoid) {
        log.info("学生个人任务完成页-任务详情");
        List<TaStChDTO13> stuPersonal4 = taStChService.stuPersonal4(stuinfoid,taskinfoid);
        return Result.success(stuPersonal4);
    }


//10.5
    /*
    * 添加任务*/
    @PostMapping("/addMission")
    public Result addMission(@RequestBody TaStCh taStCh) {
        log.info("添加任务");
        taStChService.addMission(taStCh);
        return Result.success();
    }

}
