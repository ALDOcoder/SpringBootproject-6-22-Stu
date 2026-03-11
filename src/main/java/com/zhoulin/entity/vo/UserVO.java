package com.zhoulin.entity.vo;

import lombok.Data;

/**
 * @Description: 登录的结果的数据封装
 * @Author: zhoulin
 * @CreateDate: 2025/6/23 16:05
 * @Version: 1.0
 */
@Data
public class UserVO {

    private Integer id;
    private String name;
    private String phone;
    private Integer roleId;
}
