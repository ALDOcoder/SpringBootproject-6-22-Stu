package com.zhoulin.entity;

import lombok.Data;

@Data
public class PasswordForm {
    private String oldPassword;

    private String newPassword;

    private String newPasswordNext;

    private  Integer userId;
    // 自定义校验注解（需配合Validator使用）
    public boolean isNewPasswordMatch() {
        return newPassword != null && newPassword.equals(newPasswordNext);
    }
}

