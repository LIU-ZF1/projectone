package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CInfo {
    private Integer id;
    private Integer classId;
    private String classname;
    private String classremark;
    private String classstatus;
}
