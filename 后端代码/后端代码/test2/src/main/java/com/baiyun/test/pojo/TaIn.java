package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaIn {
    private Integer id;
    private String taskname;
    private Integer subjectinfoid;
    private Integer teacherinfoid;
    private String taskremark;
    private String taskstatus;
}
