package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaStCh {
    private Integer id;
    private Integer stuinfoid;
    private Integer taskinfoid;
    private Integer stepno;
    private String stepname;
    private Integer steppercent;
    private Integer toScores;
    private LocalDateTime time;
    private Integer stepContinue;

}
