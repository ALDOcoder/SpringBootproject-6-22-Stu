package com.zhoulin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhoulin.entity.Student;
import org.apache.ibatis.annotations.Mapper;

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
public interface StudentMapper extends BaseMapper<Student> {
    List<Student> findAll();
}
