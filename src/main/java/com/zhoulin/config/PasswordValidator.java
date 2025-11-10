package com.zhoulin.config;

import org.springframework.util.StringUtils;

public class PasswordValidator {
    // 旧密码校验
    public static boolean validateOldPassword(String oldPassword, String userPassword) {
        if (!StringUtils.hasText(oldPassword) || !StringUtils.hasText(userPassword)) {
            return false;
        }
        return oldPassword.equals(userPassword);
    }

    // 新密码格式校验
    public static boolean validateNewPasswordFormat(String newPassword) {
        if (!StringUtils.hasText(newPassword)) {
            return false;
        }
        // 正则表达式：4-8位数字
        return newPassword.matches("^\\d{4,8}$");
    }

    // 新密码一致性校验
    public static boolean validateNewPasswordMatch(String newPassword, String newPasswordNext) {
        return newPassword != null && newPassword.equals(newPasswordNext);
    }
}