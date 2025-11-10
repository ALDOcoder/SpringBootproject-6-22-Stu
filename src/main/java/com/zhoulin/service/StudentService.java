package com.zhoulin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zhoulin.entity.Student;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zhoulin
 * @since 2025-06-23
 */
public interface StudentService extends IService<Student> {
    List<Student> findAll();
}
