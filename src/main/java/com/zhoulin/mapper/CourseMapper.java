package com.zhoulin.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhoulin.entity.Course;
import com.zhoulin.entity.CourseCustom;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zhoulin
 * @since 2025-06-23
 */
@Mapper
public interface CourseMapper extends BaseMapper<Course> {
    IPage<CourseCustom> listPage(
            @Param("page") IPage<CourseCustom> page,
            @Param("ew") Wrapper Wrapper
    );

    List<Course> findAll();

    List<CourseCustom> selectCourse();
    List<CourseCustom> selectCourse(String tname);
}
