package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TaStChDTO1 {
    private String name;
    private String taskname;
    private String stepname;
    private Integer stepContinue;
    private String steporderstr;
    private Integer TaskProgress;
}
