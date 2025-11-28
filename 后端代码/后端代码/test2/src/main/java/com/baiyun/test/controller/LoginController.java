package com.baiyun.test.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baiyun.test.pojo.ClassDto;
import com.baiyun.test.pojo.Result;
import com.baiyun.test.pojo.TeIn;
import com.baiyun.test.service.CInfoService;
import com.baiyun.test.service.TeInService;
import com.baiyun.test.service.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/api")
@RestController
public class LoginController {

    @Autowired
    private TeInService teInService;
    @Autowired
    private CInfoService cInfoService;
@PostMapping("/login")
//    @PostMapping("/api/login")
    public Result login(@RequestBody String name) {
        log.info("教师登录: {}", name);
        JSONObject obj = JSON.parseObject(name);

        TeIn e = teInService.login(obj.getString("name"));

        //登录成功,生成令牌,下发令牌
        if (e != null) {
            Map<String, Object> claims = new HashMap<>();
            claims.put("name", e.getName());

            String jwt = JwtUtils.generateJwt(claims); //jwt包含了当前登录的员工信息
            return Result.success(jwt);
        }

        //登录失败, 返回错误信息
        return Result.error("用户名错误");
    }
@GetMapping("/teacherSelect")
//    @GetMapping("/api/teacherSelect")
    public Result list() {
        log.info("获取班级与课程");
        List<ClassDto> classList = cInfoService.list();
        return Result.success(classList);
    }
}

