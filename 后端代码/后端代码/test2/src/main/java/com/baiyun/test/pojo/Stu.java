package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Stu {
    private Integer id;
    private String stuId;
    private String name;
    private Integer classinfoid;
    private String ip;
    private Integer port;
    private Integer linkstatus;
    private String pictureurl;
}
