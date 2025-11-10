package com.zhoulin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhoulin.entity.Course;
import com.zhoulin.entity.CourseCustom;
import com.zhoulin.entity.Teacher;
import com.zhoulin.mapper.CourseMapper;
import com.zhoulin.service.CourseService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zhoulin
 * @since 2025-06-23
 */
@Service
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course> implements CourseService {

    @Resource
    private CourseMapper courseMapper;

    @Override
    public List<Course> findAll() {
        return courseMapper.findAll();
    }

    @Override
    public List<CourseCustom> selectCourse() {
        return courseMapper.selectCourse();
    }

    @Override
    public IPage<CourseCustom> listPage(IPage<CourseCustom> page, QueryWrapper<CourseCustom> queryWrapper) {
        return courseMapper.listPage(page, queryWrapper);
    }

    @Override
    public List<CourseCustom> selectCourse(Teacher teacher) {
        if(teacher.getRoleId()==1){
            String tname = teacher.getName();
            return courseMapper.selectCourse(tname);
        }
        return courseMapper.selectCourse();

    }
}
