package com.zhoulin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhoulin.config.MyPage;
import com.zhoulin.config.PasswordValidator;
import com.zhoulin.config.Result;
import com.zhoulin.entity.PasswordForm;
import com.zhoulin.entity.Student;
import com.zhoulin.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author zhoulin
 * @since 2025-06-23
 */
@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/findAll")
    public Result findAll() {
        List<Student> list= studentService.list();
        return list.size()>0?Result.sucessful(list, (long) list.size()):Result.fail();
    }

    //修改或保存
    @PostMapping("/saveOrUpdate")
    public Result updateOrMod(@RequestBody Student student){
         Boolean result= studentService.saveOrUpdate( student);
         return result==true?Result.sucessful(): Result.fail();
    }
    @GetMapping("/delete/{id}")
    // stucourse 表的外键约束，添加 ON DELETE CASCADE 选项，实现级联删除。
    public Result delete(@PathVariable Integer id){
        return studentService.removeById(id)?Result.sucessful():Result.fail();
    }

    //登录
    @PostMapping("/login")
    public Result listPage(@RequestBody Student student) {

        Integer id=student.getId();
        System.out.println(id);
        String password=student.getPassword();
        System.out.println(password);
        System.out.println(id);
        List<Student> list= studentService.lambdaQuery()
               .eq(Student::getId,student.getId())
               .eq(Student::getPassword,student.getPassword()).list();
       if (list.size()>0){
           Student student1=list.get(0);
           Integer total= list.size();
           return Result.sucessful(student1,Long.valueOf(total));
       }
       return Result.fail();
    }
    //findAll<只需要student的id和name>用于新增操作,不需要其他的数据
    @GetMapping("/findByNameAndId")
    public Result find(){
       List<Student> list= studentService.findAll();
       return list.size()>0?Result.sucessful(list,(long) list.size()):Result.fail();
    }

    //模糊查询
    @PostMapping("/listPage")
    public Result listpage1(@RequestBody MyPage myPage) {
        // 1. 校验myPage对象是否为null
        if (myPage == null) {
            return Result.fail("请求参数myPage不能为空");
        }

        // 2. 校验hashMap是否存在且非空
        HashMap map = myPage.getHashMap();
        if (map == null) {
            return Result.fail("hashMap参数不能为空");
        }
        String name=(String) map.get("name");
        String sex=(String) map.get("sex");
        String perssional=(String) map.get("perssional");
        String classes=(String) map.get("classes");
        // 3. 安全获取id参数（先判空再转换）
        Object idObj = map.get("id");
        if (idObj == null) {
            return Result.fail("id参数不存在");
        }
        // 确保idObj是Integer类型再转换
        if (!(idObj instanceof Integer)) {
            return Result.fail("id参数类型错误，应为Integer");
        }
        Integer id = (Integer) idObj;

        IPage<Student> page = new Page<>();
        page.setSize(myPage.getPageSize());
        page.setCurrent(myPage.getCurentPageNo());
        LambdaQueryWrapper<Student> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.like(Student::getId, id);
        if(StringUtils.isNotBlank(name)&&!"null".equals(name)){
            lambdaQueryWrapper.like(Student::getName,name);
        }
        if(StringUtils.isNotBlank(sex)&&!"null".equals(sex)){
            lambdaQueryWrapper.like(Student::getSex,sex);
        }
        if(StringUtils.isNotBlank(perssional)&&!"null".equals(perssional)){
            lambdaQueryWrapper.like(Student::getPerssional,perssional);
        }
        if(StringUtils.isNotBlank(classes)&&!"null".equals(classes)){
            lambdaQueryWrapper.like(Student::getClasses,classes);
        }
        IPage<Student> result = studentService.page(page, lambdaQueryWrapper);
        if (result.getTotal() > 0) {
            return Result.sucessful(result.getRecords(), result.getTotal());
        }
        return Result.fail();
    }
    @PostMapping("/updatePassword")
    public Result updatePassword(@RequestBody PasswordForm form) {
        Student stu=studentService.getById(form.getUserId());
        // 获取用户当前密码
        String userPassword = StringUtils.toStringTrim(stu.getPassword());

        // 1. 旧密码校验
        if (!PasswordValidator.validateOldPassword(form.getOldPassword(), userPassword)) {
            return Result.fail("旧密码不正确");
        }

        // 2. 新密码格式校验
        if (!PasswordValidator.validateNewPasswordFormat(form.getNewPassword())) {
            return Result.fail("新密码需为4-8位数字");
        }

        // 3. 新密码一致性校验
        if (!PasswordValidator.validateNewPasswordMatch(form.getNewPassword(), form.getNewPasswordNext())) {
            return Result.fail("两次输入的新密码不一致");
        }

        // 所有校验通过，执行密码更新
        stu.setPassword(form.getNewPassword());
        studentService.saveOrUpdate(stu);
        return Result.sucessful();
    }

}
