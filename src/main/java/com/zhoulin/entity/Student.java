package com.zhoulin.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author zhoulin
 * @since 2025-06-23
 */
@Getter
@Setter
public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 学号
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 姓名
     */
    private String name;

    /**
     * 密码
     */
    private String password;

    /**
     * 性别 1为男 2为女
     */
    private String sex;

    /**
     * 院系
     */
    private String perssional;

    /**
     * 年龄
     */
    private Integer age;

    /**
     * 班级
     */
    private String classes;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 角色id
     */
    @TableField("roleId")
    private Integer roleId;
}
