package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TaInDTO {
    private Integer id;
//    用taskinfoid的stepname
    private String taskname;
//    用taskinfo的taskremark
    private String taskremark;
    private Integer taskstatus;
//    还未确定
//    private Integer 任务时间time;

}
