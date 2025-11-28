package com.baiyun.test.service;

import com.baiyun.test.pojo.*;

import java.util.List;

public interface TaStChService {

    List<TaStChDTO> getMission();

    List<TaStChDTO1> getProgress();

    List<TaStChDTO2> getClassProgress();

    String getMissionName();

    List<TaStChDTO3> getMissionList();

    List<TaStChDTO3> getMissionListById(Integer id);

    void deleteMission(Integer id);

    void deleteMissions(List<Integer> ids);

    Double getMissionRate();

    List<TaStChDTO4> getStayTime();

    List<TaStChDTO5> getContentPerStep();

    List<TaStChDTO6> getFinishedStudent();

    List<TaStChDTO7> getUnfinishedStudent();

    Integer getAllMission(Integer stuinfoid);

    Integer getFinishedMission(Integer stuinfoid);

    List<TaStChDTO8> getStu(Integer stuinfoid);

    TaStChDTO9 stuPersonal(Integer stuinfoid);

    TaStChDTO10 stuPersonal1(Integer stuinfoid,Integer taskinfoid);

    TaStChDTO11 stuPersonal2(Integer stuinfoid,Integer taskinfoid);

    List<TaStChDTO12> stuPersonal3(Integer stuinfoid,Integer taskinfoid);

    List<TaStChDTO13> stuPersonal4(Integer stuinfoid,Integer taskinfoid);


    void addMission(TaStCh taStCh);


    List<TaStChDTO14> getAverageRate(Integer taskinfoid);

    List<TaStChDTO6> getFinishedStudentList(Integer taskinfoid);

    List<TaStChDTO7> getUnfinishedStudentList(Integer taskinfoid);
}
