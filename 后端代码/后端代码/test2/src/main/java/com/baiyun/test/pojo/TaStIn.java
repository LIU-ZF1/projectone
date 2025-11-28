package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaStIn {
    private Integer id;
    private Integer taskinfoid;
    private Integer stepno;
    private String stepname;
    private String steporderstr;
    private String stepresultkeys;
    private String steppercent;
    private String toScores;

}
