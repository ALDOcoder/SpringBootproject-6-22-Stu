package com.zhoulin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhoulin.entity.Stucourse;
import com.zhoulin.entity.StucourseCustom;
import com.zhoulin.mapper.StucourseMapper;
import com.zhoulin.service.StucourseService;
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
public class StucourseServiceImpl extends ServiceImpl<StucourseMapper, Stucourse> implements StucourseService {

    @Resource
    private StucourseMapper stucourseMapper;
    @Override
    public IPage<StucourseCustom> listPage(IPage<StucourseCustom> page, QueryWrapper<StucourseCustom> queryWrapper) {
        return stucourseMapper.listPage(page,queryWrapper);
    }

    @Override
    public List<StucourseCustom> selectStudent(Integer cid) {
        return stucourseMapper.selectStudent(cid);
    }

    @Override
    public Boolean updateScore(Stucourse stucourse) {
        return stucourseMapper.updateScore( stucourse);
    }
}
