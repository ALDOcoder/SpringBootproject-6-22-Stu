package com.zhoulin.MP;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.zhoulin.entity.Student;
import com.zhoulin.mapper.StudentMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

@SpringBootTest
public class MPtest {

    @Autowired
    private StudentMapper studentMapper;


    @Test
    void TestInsert(){
        Student student = new Student();
        student.setId(1111);
        student.setName("zhoulin11");
        student.setPassword("<PASSWORD>");
        student.setAge(18);
        student.setRoleId(2);
        studentMapper.insert( student);
    }

    @Test
    void TestUpdate(){
        Student student = new Student();
        student.setId(1111);
        student.setName("zhoulin牛逼");
        student.setPassword("<PASSWORD>lala");

        studentMapper.updateById( student);
    }

    @Test
    void TestSelect(){
        Student student = studentMapper.selectById(1111);
        System.out.println(student);
    }
    @Test
    void TestDelete(){
        int result = studentMapper.deleteById(1111);
        System.out.println(result);
    }

    // 批量查询
    @Test
    void TestSelectlist(){
        System.out.println(studentMapper.selectBatchIds( Arrays.asList(812032208,812032209,812032210)));
    }

    //条件查询 名字有“黄" 的 年级 大于 18
    @Test
    void TestSelectlist1(){
        //1. 创建条件
       QueryWrapper<Student> wrapper = new QueryWrapper<Student>()
               .select("id","name","age") //指定查询字段
               .like("name","黄") //指定查询条件 name 字段带有"黄"
               .ge("age",18); //年龄大于18
       //2.查询
       List<Student> students = studentMapper.selectList(wrapper);

       students.forEach(System.out::println);
    }

    @Test
    void TestUpdate1(){
        //更新的数据
        Student student = new Student();
        student.setName("周林");
        student.setAge(21);
        //跟新的条件
        QueryWrapper<Student> wrapper = new QueryWrapper<Student>()
                .eq("id",812032208);
        studentMapper.update(student,wrapper);
    }

    @Test
    void TestUpdate2(){
        //跟新的条件
        UpdateWrapper<Student> wrapper = new UpdateWrapper<Student>()
                .setSql("age=age+100")
                .in("id",812032208,812032209);
        studentMapper.update(null,wrapper);
    }

    @Test
    void TestLambdaQueryWrapper3(){
        //查询年龄小于18
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<Student>()
                .select(Student::getId,Student::getName,Student::getAge)
                .like(Student::getName,"黄")
                .ge(Student::getAge,18);
        List<Student> students = studentMapper.selectList(wrapper);
        students.forEach(System.out::println);
    }

    @Test
    void TestLambdaQueryWrapper4(){

    }
}
