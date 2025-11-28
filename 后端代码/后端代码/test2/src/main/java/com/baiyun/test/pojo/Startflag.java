package com.baiyun.test.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Startflag {
    private Integer id;
    private Integer taskinfoid;
    private Integer flag;
    private LocalDateTime time;
}
