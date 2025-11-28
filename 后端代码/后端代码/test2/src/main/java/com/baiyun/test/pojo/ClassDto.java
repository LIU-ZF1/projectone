package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClassDto {
    /*
    * 该DTO类用于登录用
    * 查询教师所选的班级与课程*/
    private String classname;
    private String subjectname;
}
