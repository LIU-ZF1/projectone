package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TaStChDTO {
    private Integer taskinfoid;
    private Integer stepno;
    private String stepname;
    private String name;
    private String stuId;
    private Integer stepContinue;
}
