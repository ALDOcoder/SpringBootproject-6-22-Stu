package com.zhoulin.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhoulin.entity.Stucourse;
import com.zhoulin.entity.StucourseCustom;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zhoulin
 * @since 2025-06-23
 */
public interface StucourseService extends IService<Stucourse> {
    IPage<StucourseCustom> listPage(IPage<StucourseCustom> page, QueryWrapper<StucourseCustom> queryWrapper);
    List<StucourseCustom> selectStudent(@Param("cid") Integer cid);
    Boolean updateScore(Stucourse stucourse);
}
