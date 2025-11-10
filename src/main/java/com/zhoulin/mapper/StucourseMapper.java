package com.zhoulin.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhoulin.entity.Stucourse;
import com.zhoulin.entity.StucourseCustom;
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
public interface StucourseMapper extends BaseMapper<Stucourse> {

    IPage<StucourseCustom> listPage(
            @Param("page") IPage<StucourseCustom> page,
            @Param("ew") Wrapper<StucourseCustom> wrapper);

    List<StucourseCustom> selectStudent(@Param("cid") Integer cid);

    Boolean updateScore(Stucourse stucourse);
}
