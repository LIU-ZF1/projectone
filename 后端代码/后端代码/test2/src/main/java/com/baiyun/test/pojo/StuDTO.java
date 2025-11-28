package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class StuDTO {
    private String stuId;
    private String name;
    private Integer steppercent;
    private Integer toScores;
}
