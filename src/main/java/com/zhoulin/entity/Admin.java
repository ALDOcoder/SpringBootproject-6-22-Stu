package com.zhoulin.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author zhoulin
 * @since 2025-06-24
 */
@Getter
@Setter
public class Admin implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 账号
     */
    private Integer id;

    /**
     * 名字admin
     */
    private String name;

    /**
     * 密码
     */
    private String password;

    /**
     * 角色id
     */
    @TableField("roleId")
    private Integer roleId;
}
