package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TaStChDTO3 {
    private Integer id;
    private String taskname;
    private String taskremark;
    private LocalDateTime time;
    private Integer  avgTaskProgress;

}
