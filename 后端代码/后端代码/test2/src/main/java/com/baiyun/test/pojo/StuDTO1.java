package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StuDTO1 {
    private String name;
    private String stuId;
    private String ip;
    private Integer port;
    private String stepname;
    private Integer mission;
}
