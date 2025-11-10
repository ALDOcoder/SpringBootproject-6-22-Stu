package com.zhoulin.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhoulin.entity.Course;
import com.zhoulin.entity.CourseCustom;
import com.zhoulin.entity.Teacher;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zhoulin
 * @since 2025-06-23
 */
public interface CourseService extends IService<Course> {
    List<Course> findAll();
    List<CourseCustom> selectCourse();
    IPage<CourseCustom> listPage(IPage<CourseCustom> page, QueryWrapper<CourseCustom> queryWrapper);
    List<CourseCustom> selectCourse(Teacher teacher);

}
