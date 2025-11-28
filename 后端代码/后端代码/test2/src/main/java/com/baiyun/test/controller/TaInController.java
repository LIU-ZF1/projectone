package com.baiyun.test.controller;

import com.baiyun.test.pojo.Result;
import com.baiyun.test.pojo.TaIn;
import com.baiyun.test.pojo.TaInDTO;
import com.baiyun.test.service.TaInService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/task")
public class TaInController {
    @Autowired
    private TaInService taInService;
//10.2 查询任务列表
    /*
     * 获取任务列表*/
    @GetMapping("/getTask")
    public Result getTaskList(TaIn taIn) {
        log.info("获取任务", taIn);
//        调用service层方法
        List<TaInDTO> taInList = taInService.getTaInList(taIn);
        return Result.success(taInList);
    }


    /*
     * 根据id删除任务*/
    @DeleteMapping("/deleteTask/{id}")
    public Result deleteTaskById(@PathVariable Integer id) {
        log.info("删除任务", id);
        taInService.deleteTaInById(id);
        return Result.success();
    }


    /*
     * 更新任务描述*/
    @PutMapping("/updateTask")
    public Result updateTaskById(@RequestBody TaIn taIn) {
        log.info("更新任务", taIn);
        taInService.updateTaInById(taIn);
        return Result.success();
    }


    /*
    * 更新任务名称*/
    @PutMapping("/updateTaskName")
    public Result updateTaskName(@RequestBody TaIn TaIn) {
        log.info("更新任务名称", TaIn);
        taInService.updateTaInName(TaIn);
        return Result.success();
    }

    @PutMapping("cleartaskStatus")
    public Result cleartaskStatus(@RequestBody TaIn TaIn) {
        log.info("清除任务状态",TaIn);
        taInService.clearTaInStatus(TaIn);
        return Result.success();
    }

    /*
     * 更新任务名称*/
    @PutMapping("/updateTaskStatus")
    public Result updateTaskStatus(@RequestBody TaIn TaIn) {
        log.info("更新任务状态", TaIn);
        taInService.updateTaInStatus(TaIn);
        return Result.success();
    }


    /*
     * 批量删除任务*/
    @DeleteMapping("/deleteTaskBatch/{ids}")
    public Result deleteTaskBa(@PathVariable List<Integer> ids) {
        log.info("批量删除任务", ids);
        taInService.deleteTaInBa(ids);
        return Result.success();
    }

    /*
    * 添加任务*/
    @PostMapping("/addTask")
    public Result addTask(@RequestBody TaIn taIn) {
        log.info("添加任务", taIn);
        taInService.addTaIn(taIn);
        List<TaInDTO> taInList = taInService.findTaInByName(taIn.getTaskname());
        return Result.success(taInList);
    }





}
