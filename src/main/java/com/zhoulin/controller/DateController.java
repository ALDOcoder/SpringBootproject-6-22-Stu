package com.zhoulin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhoulin.config.MyPage;
import com.zhoulin.config.Result;
import com.zhoulin.entity.Date;
import com.zhoulin.service.DateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author zhoulin
 * @since 2025-06-28
 */
@RestController
@RequestMapping("/date")
public class DateController {

    @Autowired
    private DateService dateService;

    @PostMapping("findAll")
    public Result listmsg() {
        List<Date> list=dateService.list();
        return Result.sucessful(list, (long) list.size());
    }

    @PostMapping("/saveOrupdate")
    public  Result SaveOrUpdate(@RequestBody Date date){
        Boolean result=dateService.saveOrUpdate(date);
        return result==true?Result.sucessful():Result.fail();
    }
    @GetMapping("/delete/{id}")
    public  Result deleteById(@PathVariable("id") Integer id){
        Boolean result=dateService.removeById(id);
        return result==true?Result.sucessful():Result.fail();
    }
    //模糊查询
    @PostMapping("/listPage")
    public Result listPage(@RequestBody MyPage myPage) throws ParseException {
        // 1. 校验myPage对象是否为null
        if (myPage == null) {
            return Result.fail("请求参数myPage不能为空");
        }

        // 2. 校验hashMap是否存在且非空
        HashMap map = myPage.getHashMap();
        if (map == null) {
            return Result.fail("hashMap参数不能为空");
        }
        String remark=(String) map.get("remark");
        String date =(String) map.get("date");
        System.out.println();
        LambdaQueryWrapper<Date> lambdaQueryWrapper= new LambdaQueryWrapper<>();
        if(StringUtils.isNotBlank(remark)){
            lambdaQueryWrapper.like(Date::getRemark,remark);
        }
        if(StringUtils.isNotBlank(date)){
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            //双亲委派机制
            java.util.Date dateObj = sdf.parse(date);
            lambdaQueryWrapper.like(Date::getDate,dateObj);
        }
        //分页记住窝
        IPage<Date> page=new Page<>();
        page.setSize(myPage.getPageSize());
        page.setCurrent(myPage.getCurentPageNo());
        //查询的数据
        IPage<Date> result=dateService.page(page,lambdaQueryWrapper);
        return result.getTotal()>0?Result.sucessful(result.getRecords() , result.getTotal()):Result.fail();

    }


    /**
     * 根据时间查询事件
     */

    @PostMapping("/findByDate")
    public Result findByDate(@RequestParam java.util.Date date) {
        LambdaQueryWrapper<Date> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.like(Date::getDate, date);
        return Result.sucessful(dateService.getOne(lambdaQueryWrapper));
    }
}
