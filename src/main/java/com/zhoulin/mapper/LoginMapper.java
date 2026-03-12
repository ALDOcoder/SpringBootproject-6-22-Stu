package com.zhoulin.mapper;


import com.zhoulin.entity.dto.UserRegisterOrLoginDTO;
import com.zhoulin.entity.vo.UserVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LoginMapper {

    UserVO selectOne(UserRegisterOrLoginDTO phone);
}
