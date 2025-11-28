package com.baiyun.test.mapper;

import com.baiyun.test.pojo.CInfo;
import com.baiyun.test.pojo.ClassDTO1;
import com.baiyun.test.pojo.ClassDto;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CInfoMapper {

    /*
    * 查询班级与课程信息*/
    @Select("select c.classname,s.subjectname from classinfo c,subjectinfo s where c.id=s.classinfoid")
    List<ClassDto> list();
    /*
     * 查询班级与课程信息*/
//    @Select("SELECT\n" +
//            "    c.classname,\n" +
//            "    GROUP_CONCAT(s.subjectname SEPARATOR ',') AS subjectname\n" +
//            "FROM\n" +
//            "    classinfo c\n" +
//            "        JOIN\n" +
//            "    subjectinfo s ON c.id = s.classinfoid\n" +
//            "GROUP BY\n" +
//            "    c.classname;")
//    List<ClassDto> list();

    /*
    * 查询班级所选课程*/
    @Select("SELECT s.subjectname\n" +
            "FROM subjectinfo s\n" +
            "         JOIN classinfo c ON s.classinfoid = c.class_id\n" +
            "WHERE c.class_id =#{classId}")
    List<ClassDTO1> list2(Integer classId);

    /*
    * 查询所有班级信息*/
    @Select("select * from classinfo")
    List<CInfo> list1();

    /*
    * 修改班级信息*/
    void updateById(CInfo cInfo);

    /*
    * 添加班级*/
    @Insert("insert into classinfo(class_id, classname, classremark, classstatus) VALUES (#{classId}, #{classname}, #{classremark}, #{classstatus})")
    void save(CInfo cInfo);

    /*
     * 删除班级*/
    @Delete("delete from classinfo where id = #{id}")
    void removeById(Integer id);



}
