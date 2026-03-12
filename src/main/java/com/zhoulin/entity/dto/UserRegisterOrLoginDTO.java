package com.zhoulin.entity.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

/**
 *  登录注册 校验手机格式类
 */
@Data
public class UserRegisterOrLoginDTO {

    @NotBlank(message = "手机号不能为空")
    @Pattern(
            regexp = "^1[3-9]\\d{9}",
            message = "手机号格式不正确（请输入11位有效手机号）"
    )
    private String phone;


    private String code;

}
