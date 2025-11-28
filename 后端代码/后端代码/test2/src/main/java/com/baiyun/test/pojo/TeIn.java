package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeIn {
    private Integer id;
    private String name;
    private String passwd;
    private String pictureurl;
}
