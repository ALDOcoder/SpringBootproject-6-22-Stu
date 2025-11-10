package com.zhoulin.entity;

import com.baomidou.mybatisplus.annotation.IdType;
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
public class Stucourse implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 课程学生关系表id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 学生id
     */
    private Integer sid;

    /**
     * 课程id
     */
    private Integer cid;

    /**
     * 成绩
     */
    private Integer score;

    /**
     * 备注
     */
    private String remark;
}
