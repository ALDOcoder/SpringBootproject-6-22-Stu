package com.zhoulin.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhoulin.config.MyPage;
import com.zhoulin.config.Result;
import com.zhoulin.entity.Course;
import com.zhoulin.entity.CourseCustom;
import com.zhoulin.service.CourseService;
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
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CourseService courseService;


    @RequestMapping("/findByNameAndId")
    public Result findAll(){
        List<Course> list= courseService.findAll();
        return list.size()>0?Result.sucessful(list,(long) list.size()):Result.fail();
    }

    @PostMapping("/save")
    public void save(@RequestBody CourseCustom course) {
        courseService.save(course);
    }
    //模糊查询
    @PostMapping("/listPage")
    public Result listPage(@RequestBody MyPage myPage){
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
        String tname=(String) map.get("tname");
        String sex=(String) map.get("sex");
        Integer roleId=(Integer) map.get("roleId");
        String username= (String) map.get("username");
        // 3. 安全获取id参数（先判空再转换）

        IPage<CourseCustom> page = new Page<>();
        page.setSize(myPage.getPageSize());
        page.setCurrent(myPage.getCurentPageNo());
        QueryWrapper<CourseCustom> queryWrapper = new QueryWrapper<>();
//        queryWrapper.apply("c.t_id","t.id"); //出现笛卡尔积
        //        queryWrapper.apply("c.name=name and t.name=tname and t.sex=sex");
        // 确保使用正确的表别名+字段名
        if (StringUtils.isNotBlank(name)) {
            queryWrapper.like("c.name", name); // 使用c.name
        }
        if("1".equals(roleId.toString())){
            queryWrapper.eq("t.name",username);
        }else{
            if (StringUtils.isNotBlank(tname)) {
                queryWrapper.like("t.name", tname); // 使用t.name
            }
        }
        if (StringUtils.isNotBlank(sex)) {
            queryWrapper.like("t.sex", sex); // 使用t.sex
        }
        // 使用正确的分页和查询条件类型调用service
        IPage<CourseCustom> result = courseService.listPage(page, queryWrapper);
        return Result.sucessful(result.getRecords(), result.getTotal());
    }
    //删除课程信息
    @GetMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){
        boolean result = courseService.removeById(id);

        return result==true?Result.sucessful():Result.fail();
    }
    //修改或保存
    @PostMapping("/saveOrUpdate")
    public Result updateOrMod(@RequestBody CourseCustom course){
        System.out.println( course);
        Boolean result= courseService.saveOrUpdate(course);
        return result==true?Result.sucessful(): Result.fail();
    }

}
