package com.zhoulin.controller;


import com.zhoulin.config.Result;
import com.zhoulin.entity.Admin;
import com.zhoulin.entity.dto.UserRegisterOrLoginDTO;
import com.zhoulin.service.LoginService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import javax.annotation.Resource;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class TestLoginController {



    @Resource
    private AdminController adminController;


    @Resource
    private LoginService loginService;

    @Autowired
    MockMvc  mockMvc;

    /**
     * 测试登录功能
     * 管理员登录
     */
    @Test
    public void testLogin() {
        Admin admin = new Admin();
        admin.setId(1);
        admin.setName("admin");
        admin.setPassword("123456");
        Result login = adminController.login(admin);
        if(login.getCode() == 200) System.out.println("login = " + login+"登录成功"   );
    }


  @Test
  void testSendCode() {
      UserRegisterOrLoginDTO userRegisterOrLoginDTO = new UserRegisterOrLoginDTO();
      userRegisterOrLoginDTO.setPhone("15658973652");
      Result sendCode = loginService.sendCode(userRegisterOrLoginDTO);
      if(sendCode.getCode() == 200) System.out.println("sendCode = " + sendCode+"发送成功"   );
  }


    /**
     * 测试注册功能
     */
    @Test
    public void testRegister() throws Exception {
        mockMvc.perform(post("/teacher/findAll"))
                .andExpect(status().isOk());
    }






    @Test
    public void testRegister1()  {
        UserRegisterOrLoginDTO userRegisterOrLoginDTO = new UserRegisterOrLoginDTO();
        userRegisterOrLoginDTO.setPhone("15658973652");
        userRegisterOrLoginDTO.setCode("2556");
        Result register = loginService.toLogin(userRegisterOrLoginDTO);
        if(register.getCode() == 200) System.out.println("register = " + register+"登录成功"   );
    }



}
