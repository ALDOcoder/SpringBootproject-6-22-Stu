package com.zhoulin.service;

import com.zhoulin.config.Result;
import com.zhoulin.entity.dto.UserRegisterOrLoginDTO;

public interface LoginService {

    // 发送验证码
    Result sendCode(UserRegisterOrLoginDTO phone);


    // 登录
    Result toLogin(UserRegisterOrLoginDTO userRegisterOrLoginDTO);
}
