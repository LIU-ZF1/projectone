package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SuIn {
    private Integer id;
    private Integer classinfoid;
    private String subjectname;
    private String subjectremark;

}
