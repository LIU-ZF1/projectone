package com.baiyun.test.controller;

import com.baiyun.test.pojo.CInfo;
import com.baiyun.test.pojo.ClassDTO1;
import com.baiyun.test.pojo.Result;
import com.baiyun.test.service.CInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/class")
public class CInfoController {

    @Autowired
    private CInfoService cInfoService;

    /*
    * 查询班级信息*/
    @GetMapping("/getClass")
    public Result getAllClass() {
        log.info("只查询班级");
        List<CInfo> cInfoList = cInfoService.list1();
        return Result.success(cInfoList);
    }


    /*
    * 查询班级所选的课程*/
    @GetMapping("/subject/{classId}")
    public Result getClassSubject(@PathVariable Integer classId){
        log.info("查询班级所选的课程,班级ID: {}", classId);
        List<ClassDTO1> subject =cInfoService.list2(classId);
//        session.setAttribute("currentClassId", classId);
//        session.setAttribute("currentSubjects", subject);
        return Result.success(subject);
    }


    /*
    * 修改班级信息*/
    @PutMapping("/updateClass/{id}")
    public Result updateClass(@PathVariable Integer id, @RequestBody CInfo cInfo){
        log.info("修改班级",id,cInfo);
//        session.getAttribute("currentClassId");
//        session.getAttribute("currentSubjects");
        cInfoService.updateById(cInfo);
        return Result.success();
    }


    /*
    * 添加班级*/
    @PostMapping("/addClass")
    public Result addClass(@RequestBody CInfo cInfo) {
        log.info("添加班级:{}", cInfo);
        cInfoService.save(cInfo);
        return Result.success();
    }


    /*
    * 删除班级*/
    @DeleteMapping("/deleteClass/{id}")
    public Result deleteClass(@PathVariable("id") Integer id) {
        log.info("删除班级", id);
        cInfoService.removeById(id);
        return Result.success();
    }
}
