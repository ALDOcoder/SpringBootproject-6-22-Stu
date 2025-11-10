package com.zhoulin.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhoulin.config.MyPage;
import com.zhoulin.config.Result;
import com.zhoulin.entity.CourseCustom;
import com.zhoulin.entity.Stucourse;
import com.zhoulin.entity.StucourseCustom;
import com.zhoulin.entity.Teacher;
import com.zhoulin.service.CourseService;
import com.zhoulin.service.StucourseService;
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
@RequestMapping("/stucourse")
public class StucourseController {

    @Autowired
    private StucourseService stucourseService;
    @Autowired
    private CourseService courseService;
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
        String cname=(String) map.get("cname");
        String tname=(String) map.get("tname");
        String sname=(String) map.get("sname");
        Integer userRoleId=(Integer) map.get("roleId");
        String userName=(String) map.get("username");
        System.out.println(cname+"=="+tname+"==="+sname);
        System.out.println(userRoleId);
        System.out.println(userName);
        // 3. 安全获取id参数（先判空再转换）

        IPage<StucourseCustom> page = new Page<>();
        page.setSize(myPage.getPageSize());
        page.setCurrent(myPage.getCurentPageNo());
        QueryWrapper<StucourseCustom> queryWrapper = new QueryWrapper<>();
//        queryWrapper.apply("c.t_id","t.id"); //出现笛卡尔积
        //        queryWrapper.apply("c.name=name and t.name=tname and t.sex=sex");
        // 确保使用正确的表别名+字段名
        if (StringUtils.isNotBlank(cname)) {
            queryWrapper.like("c.name", cname); // 使用c.name
        }
        if (StringUtils.isNotBlank(tname)) {
            queryWrapper.like("t.name", tname); // 使用t.name
        }
        if (StringUtils.isNotBlank(sname)) {
            queryWrapper.like("s.name",sname); // 使用s.name
        }
        if(userRoleId==2){
            queryWrapper.eq("s.name",userName);
        }else if(userRoleId==1){
            queryWrapper.eq("t.name",userName);
        }
        // 使用正确的分页和查询条件类型调用service
        IPage<StucourseCustom> result = stucourseService.listPage(page, queryWrapper);
        return Result.sucessful(result.getRecords(), result.getTotal());
    }

    @GetMapping("/delete/{id}")
    public Result deleteById(@PathVariable("id") Integer id){
        Boolean result=stucourseService.removeById(id);
        return result==true?Result.sucessful():Result.fail("id错误");
    }

    @PostMapping("/saveOrupdate")
    public Result SaveOrUpdate(@RequestBody StucourseCustom stucourse){
        Boolean result=stucourseService.saveOrUpdate(stucourse);
        return result==true?Result.sucessful():Result.fail();
    }
    //查询course的name 和 id 和教师name
    @PostMapping("/selectCourse")
    public Result selectCourse(@RequestBody Teacher teacher){
        System.out.println(teacher.getName());
        System.out.println(teacher.getRoleId());
        System.out.println(teacher.getId());
        List<CourseCustom> list = courseService.selectCourse(teacher);
        return Result.sucessful(list, (long)list.size());
    }

    @GetMapping("/selectStudent")
    public Result selectStudent(@RequestParam("cid") Integer cid){
        List<StucourseCustom> list = stucourseService.selectStudent(cid);
        return list.size() > 0 ? Result.sucessful(list, (long)list.size()):Result.fail();
    }

    @PostMapping("/updateScore")
    public Result updateScore(@RequestBody  Stucourse stucourse){
        Boolean result= stucourseService.updateScore(stucourse);
        return result==true?Result.sucessful():Result.fail();
    }
}
