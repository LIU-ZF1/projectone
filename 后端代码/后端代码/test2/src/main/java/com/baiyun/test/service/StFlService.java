package com.baiyun.test.service;

import com.baiyun.test.pojo.Startflag;

import java.util.List;

public interface StFlService {

    void addFlag(Startflag startflag);
    List<Startflag> getFlag();

    void clearFlag();

    void updateFlag(Startflag startflag);
}
