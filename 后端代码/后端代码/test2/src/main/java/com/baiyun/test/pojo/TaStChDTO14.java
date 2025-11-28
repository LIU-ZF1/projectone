package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class TaStChDTO14 {
    private String taskname;
    private String stepname;
    private LocalDateTime time;
    private Integer steppercent;
    private Integer stepContinue;
    private String taskremark;
    private Integer avgRate;
}
