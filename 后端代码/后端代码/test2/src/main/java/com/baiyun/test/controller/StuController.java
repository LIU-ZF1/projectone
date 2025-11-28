package com.baiyun.test.controller;

import com.baiyun.test.pojo.*;
import com.baiyun.test.service.StuService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@RestController
@RequestMapping("/api/stuinfo")
public class StuController {
    @Autowired
    private StuService stuService;

//2.1
    /*
     * 获取全部学生信息
     * */
    @GetMapping("/list")

    public Result list() {
        log.info("获取全部学生信息");
        List<Stu> stuList = stuService.list1();
        return Result.success(stuList);
    }

//2.2
    /*
     * 根据id获取学生信息
     * @param*/
    @GetMapping("/getById/{stuId}")
    public Result getById(@PathVariable String stuId) {
        log.info("根据id获取学生信息",stuId);
        Stu stu = stuService.getById(stuId);
        return Result.success(stu);
    }
    /*
     * 根据姓名获取学生信息
     * @param*/
    @GetMapping("/getByName/{name}")
    public Result getByName(@PathVariable String name) {
        log.info("根据姓名获取学生信息", name);
        Stu stu = stuService.getByName(name);
        return Result.success(stu);
    }


    //2.3
    /*
     * 添加学生信息
     * @param*/
    @PostMapping("/add")
    public Result add(@RequestBody Stu stu) {
        log.info("添加学生信息", stu);
//        调用service层方法
        stuService.add(stu);
        return Result.success();
    }


    //2.4
    /*
     * 批量删除学生信息*/
    @DeleteMapping("/deleteStuBatch/{ids}")
    public Result deleteStuBatch(@PathVariable List<Integer> ids) {
        log.info("批量删除学生信息", ids);
        stuService.deleteStuBatch(ids);
        return Result.success();
    }


//2.5
    /*
     * 根据id删除学生信息
     * @param*/
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("根据id删除学生信息", id);
//        调用service层方法
        stuService.delete(id);
        return Result.success();
    }


//2.6
    /*
     * 修改学生信息
     * @param*/
    @PutMapping("/update")
    public Result update(@RequestBody Stu stu) {
        log.info("修改学生信息",stu);
//        调用service层方法
        stuService.update(stu);
        return Result.success();
    }

//3.2
    /*
     * 获取学生全部信息
     * */
    @GetMapping("/getAll")
    public Result<List<StuDTO>> getAll() {
        log.info("获取学生全部信息");
        List<StuDTO> stuDTOList = stuService.getAll();
        return Result.success(stuDTOList);
    }

//6.2
    /*
    * 显示学生任务进度列表*/
    @GetMapping("/current/list")
    public Result currentList() {
        log.info("显示学生任务进度列表");
        List<StuDTO1> stuList = stuService.currentList();
        return Result.success(stuList);
    }


//8.5学生个人信息显示
    @GetMapping("/personal/{id}")
    public Result personal(@PathVariable Integer id) {
        log.info("学生个人信息显示", id);
        List<StuDTO2> stu = stuService.getId(id);
        return Result.success(stu);
    }


}


