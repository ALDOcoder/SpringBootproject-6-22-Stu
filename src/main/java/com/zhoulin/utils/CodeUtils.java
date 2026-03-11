package com.zhoulin.utils;

/**
 * 验证码工具类
 */
public class CodeUtils {


    /**
     * 生成4位验证码
     * @return
     */
    public static String generateCode() {
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            int random = (int) (Math.random() * 10);
            code.append(random);
        }
        return code.toString();
    }

    /**
     * 名字生成器
     */
    public static String generateName() {
        StringBuilder name = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            int random = (int) (Math.random() * 26);
            name.append((char) ('v' + random));

        }
        return name.toString();

    }


}
