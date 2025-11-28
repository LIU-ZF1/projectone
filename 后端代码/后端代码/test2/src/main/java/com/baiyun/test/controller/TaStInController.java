package com.baiyun.test.controller;

import com.baiyun.test.pojo.Result;
import com.baiyun.test.pojo.TaStIn;
import com.baiyun.test.service.TaStInService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/setup")
public class TaStInController {
    @Autowired
    private TaStInService taStInService;

    /*
     * 获取全部指令*/
    @GetMapping("/selAll")
    public Result selall() {

        log.info("获取全部指令");
        List<TaStIn> TaStInList = taStInService.list();
        return Result.success(TaStInList);

    }


    /*
     * 添加指令*/
    @PostMapping("/addPoint")
    public Result addcheck(@RequestBody TaStIn taStIn) {
        log.info("添加指令", taStIn);
        taStInService.add(taStIn);
        return Result.success();
    }


    /*
     * 修改指令*/
    @PutMapping("/updatePoint")
    public Result updatecheck(@RequestBody TaStIn taStIn) {
        log.info("修改指令", taStIn);
        taStInService.update(taStIn);
        return Result.success();
    }


    /*
     * 删除指令*/
    @DeleteMapping("/deletePoint/{taskinfoid}/{stepname}")
    public Result deletePoint(@PathVariable Integer taskinfoid, @PathVariable String stepname) {
        log.info("删除指令", taskinfoid,stepname);
        taStInService.delete(taskinfoid,stepname);
        return Result.success();
    }

}
