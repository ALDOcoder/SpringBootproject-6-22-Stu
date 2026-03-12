package com.zhoulin.controller;


import com.zhoulin.config.Result;
import com.zhoulin.entity.dto.UserRegisterOrLoginDTO;
import com.zhoulin.service.LoginService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class LoginController {

    private  final LoginService loginService;


    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }


    @GetMapping("/sendCode")
    public Result sendCode(@Validated @RequestBody UserRegisterOrLoginDTO
                                       userRegisterOrLoginDTO){
        //校验手机格式
        return loginService.sendCode(userRegisterOrLoginDTO);
    }


    @PostMapping("/tologin")
    public Result toLogin(@Validated @RequestBody UserRegisterOrLoginDTO
                                       userRegisterOrLoginDTO){
        //校验手机格式
        return loginService.toLogin(userRegisterOrLoginDTO);
    }
}
