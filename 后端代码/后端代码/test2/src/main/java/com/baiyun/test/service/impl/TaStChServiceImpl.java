package com.baiyun.test.service.impl;

import com.baiyun.test.mapper.TaStChMapper;
import com.baiyun.test.pojo.*;
import com.baiyun.test.service.TaStChService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaStChServiceImpl implements TaStChService {
    @Autowired
    private TaStChMapper TaStChMapper;


    @Override
    public List<TaStChDTO> getMission() {
        return TaStChMapper.getMission();
    }

    @Override
    public List<TaStChDTO1> getProgress() {
        return TaStChMapper.getProgress();
    }

    @Override
    public List<TaStChDTO2> getClassProgress() {
        return TaStChMapper.getClassProgress();
    }

    @Override
    public String getMissionName() {
        return TaStChMapper.getMissionName();
    }

    @Override
    public List<TaStChDTO3> getMissionList() {
        return TaStChMapper.getMissionList();
    }

    @Override
    public List<TaStChDTO3> getMissionListById(Integer id) {
        return TaStChMapper.getMissionListById(id);
    }

    @Override
    public void deleteMission(Integer id) {
        TaStChMapper.deleteMission(id);
    }

    @Override
    public void deleteMissions(List<Integer> ids) {
        TaStChMapper.deleteMissions(ids);
    }

    @Override
    public Double getMissionRate() {
        return TaStChMapper.getMissionRate();
    }

    @Override
    public List<TaStChDTO4> getStayTime() {
        return TaStChMapper.getStayTime();
    }

    @Override
    public List<TaStChDTO5> getContentPerStep() {
        return TaStChMapper.getContentPerStep();
    }

    @Override
    public List<TaStChDTO6> getFinishedStudent() {
        return TaStChMapper.getFinishedStudent();
    }

    @Override
    public List<TaStChDTO7> getUnfinishedStudent() {
        return TaStChMapper.getUnfinishedStudent();
    }

    @Override
    public Integer getAllMission(Integer stuinfoid) {
        return TaStChMapper.getAllMission(stuinfoid);
    }

    @Override
    public Integer getFinishedMission(Integer stuinfoid) {
        return TaStChMapper.getFinishedMission(stuinfoid);
    }

    @Override
    public List<TaStChDTO8> getStu(Integer stuinfoid) {
        return TaStChMapper.getStu(stuinfoid);
    }

    @Override
    public TaStChDTO9 stuPersonal(Integer stuinfoid) {
        return TaStChMapper.stuPersonal(stuinfoid);
    }

    @Override
    public TaStChDTO10 stuPersonal1(Integer stuinfoid,Integer taskinfoid) {
        return TaStChMapper.stuPersonal1(stuinfoid,taskinfoid);
    }

    @Override
    public TaStChDTO11 stuPersonal2(Integer stuinfoid,Integer taskinfoid) {
        return TaStChMapper.stuPersonal2(stuinfoid,taskinfoid);
    }

    @Override
    public List<TaStChDTO12> stuPersonal3(Integer stuinfoid,Integer taskinfoid) {
        return TaStChMapper.stuPersonal3(stuinfoid,taskinfoid);
    }

    @Override
    public List<TaStChDTO13> stuPersonal4(Integer stuinfoid,Integer taskinfoid) {
        return TaStChMapper.stuPersonal4(stuinfoid,taskinfoid);
    }

    @Override
    public void addMission(TaStCh taStCh) {
        TaStChMapper.addMission(taStCh);
    }

    @Override
    public List<TaStChDTO14> getAverageRate(Integer taskinfoid) {
        return TaStChMapper.getAverageRate(taskinfoid);
    }

    @Override
    public List<TaStChDTO6> getFinishedStudentList(Integer taskinfoid) {
        return TaStChMapper.getFinishedStudentList(taskinfoid);
    }

    @Override
    public List<TaStChDTO7> getUnfinishedStudentList(Integer taskinfoid) {
        return TaStChMapper.getUnfinishedStudentList(taskinfoid);
    }


}
