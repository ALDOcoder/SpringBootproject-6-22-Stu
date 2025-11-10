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
 * @since 2025-06-23
 */
@Getter
@Setter
public class Course implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 课程编号6院系+班级+随机
     */

    private Integer id;

    /**
     * 课程名称
     */
    private String name;

    /**
     * 外键教师id
     */
    private Integer tid;

    private String classtime;
    private String postion;
    @TableField(value = "peopleNumber")
    private Integer peopleNumber;
}
