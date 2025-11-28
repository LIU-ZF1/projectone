package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class TaStChDTO11 {
    private LocalDateTime time;
    private Integer stepContinue;
    private String currentStep;
    private String taskname;
}
