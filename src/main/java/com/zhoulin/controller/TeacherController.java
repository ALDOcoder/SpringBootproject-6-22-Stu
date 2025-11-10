package com.zhoulin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhoulin.config.MyPage;
import com.zhoulin.config.PasswordValidator;
import com.zhoulin.config.Result;
import com.zhoulin.entity.PasswordForm;
import com.zhoulin.entity.Teacher;
import com.zhoulin.service.TeacherService;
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
@RequestMapping("/teacher")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;


    @RequestMapping("/findAll")
    public Result findAll(){
        List<Teacher> list= teacherService.list();
        return list.size() > 0 ? Result.sucessful(list, (long) list.size()) : Result.fail();
    }
    @PostMapping("/save")
    public void add(@RequestBody Teacher teacher) {
        teacherService.save(teacher);
    }

    @GetMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        return teacherService.removeById(id) ? Result.sucessful() : Result.fail();
    }
    @PostMapping("/login")
    public Result listPage(@RequestBody Teacher teacher) {

        Integer id=teacher.getId();
        System.out.println(id);
        String password=teacher.getPassword();
        System.out.println(password);
        System.out.println(id);
        List<Teacher> list= teacherService.lambdaQuery()
                .eq(Teacher::getId,teacher.getId())
                .eq(Teacher::getPassword,teacher.getPassword()).list();
        if (list.size()>0){
            Teacher teacher1=list.get(0);
            Integer total= list.size();
            return Result.sucessful(teacher1,Long.valueOf(total));
        }
        return Result.fail();
    }
    //模糊查询
    @PostMapping("/listPage")
    public Result listPage1(@RequestBody MyPage myPage){
        HashMap map=myPage.getHashMap();
        Integer id= (Integer) map.get("id");
        String name= (String) map.get("name");
        String sex= (String)  map.get("sex");
        LambdaQueryWrapper<Teacher> lambdaQueryWrapper=new LambdaQueryWrapper<>();
        lambdaQueryWrapper.like(Teacher::getId,id);
        IPage<Teacher> page=new Page<>();
        page.setSize(myPage.getPageSize());
        page.setCurrent(myPage.getCurentPageNo());
        if(StringUtils.isNotBlank(name)){
            lambdaQueryWrapper.like(Teacher::getName,name);
        }
        if (StringUtils.isNotBlank(sex)){
            lambdaQueryWrapper.like(Teacher::getSex,sex);
        }
        IPage<Teacher> result=teacherService.page(page,lambdaQueryWrapper);
        if(result.getTotal()>0){
            return Result.sucessful(result.getRecords() , result.getTotal());
        }
        return Result.fail();
    }
    //修改或保存
    @PostMapping("/saveOrUpdate")
    public Result updateOrMod(@RequestBody Teacher teacher){
        teacherService.saveOrUpdate( teacher);
        return Result.sucessful();
    }

    //修改密码并校验数据
    @PostMapping("/updatePassword")
    public Result updatePassword(@RequestBody PasswordForm form) {
        Teacher tea=teacherService.getById(form.getUserId());
        // 获取用户当前密码
        String userPassword = StringUtils.toStringTrim(tea.getPassword());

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
        tea.setPassword(form.getNewPassword());
        teacherService.saveOrUpdate(tea);
        return Result.sucessful();
    }

}
