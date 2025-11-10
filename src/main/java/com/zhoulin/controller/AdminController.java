package com.zhoulin.controller;

import com.zhoulin.config.Result;
import com.zhoulin.entity.Admin;
import com.zhoulin.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author zhoulin
 * @since 2025-06-24
 */
@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;


    @PostMapping("/login")
    public Result login(@RequestBody Admin admin){
        List<Admin> list=adminService.lambdaQuery()
                .eq(Admin::getId,admin.getId())
                .eq(Admin::getPassword,admin.getPassword())
                .list();
        if(list.size()>0) {
            //候补补的，返回给前端的时一个list的数组，导致存入session中的也是数组，导致admin。name取不到值
            Admin admin1=list.get(0);
            int total=list.size();
            return Result.sucessful(admin1,Long.valueOf(total));
        }
        return Result.fail();
    }

}
