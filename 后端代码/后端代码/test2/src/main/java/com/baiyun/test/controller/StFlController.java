package com.baiyun.test.controller;


import com.baiyun.test.pojo.Result;
import com.baiyun.test.pojo.Startflag;
import com.baiyun.test.service.StFlService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/flag")
public class StFlController {
    @Autowired
    private StFlService stFlService;

    @PostMapping("/addFlag")
    public Result addFlag(@RequestBody Startflag startflag) {
        log.info("添加flag",startflag);
        stFlService.addFlag(startflag);
        return Result.success(startflag);
    }

    @GetMapping("/getFlag")
    public Result getFlag() {
        log.info("获取所有的任务flag状态");
        List<Startflag> startflags = stFlService.getFlag();
        return Result.success(startflags);
    }

    @PutMapping("/clearFlag")
    public Result clearFlag() {
        log.info("清除flag状态");
        stFlService.clearFlag();
        return Result.success();
    }

//    10.4启用任务
    @PutMapping("/updateFlag")
    public Result updateFlag(@RequestBody Startflag startflag) {
        log.info("启用任务id:{}" );
        stFlService.updateFlag(startflag);
        return Result.success();
    }

}
