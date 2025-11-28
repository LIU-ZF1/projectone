package com.baiyun.test.controller;

import com.baiyun.test.pojo.Result;
import com.baiyun.test.pojo.TeIn;
import com.baiyun.test.service.TeInService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/teIn")
public class TeInController {
    @Autowired
    private TeInService teInService;

    /*
     * 添加教师信息接口*/
    @PostMapping("/register")
    public Result register(@RequestBody TeIn teIn) {
        log.info("register teIn: {}", teIn);
//        调用service层的register方法
        teInService.register(teIn);
        return Result.success();
    }

}
