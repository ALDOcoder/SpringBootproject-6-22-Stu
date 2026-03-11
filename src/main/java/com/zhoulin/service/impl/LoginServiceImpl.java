package com.zhoulin.service.impl;


import com.zhoulin.config.Result;
import com.zhoulin.entity.Student;
import com.zhoulin.entity.dto.UserRegisterOrLoginDTO;
import com.zhoulin.entity.vo.UserVO;
import com.zhoulin.mapper.LoginMapper;
import com.zhoulin.mapper.StudentMapper;
import com.zhoulin.service.LoginService;
import com.zhoulin.utils.CodeUtils;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class LoginServiceImpl implements LoginService {

    private final RedissonClient redissonClient;

    private final LoginMapper loginMapper;

    private  final StudentMapper studentMapper;

    public LoginServiceImpl(RedissonClient redissonClient, LoginMapper loginMapper , StudentMapper studentMapper) {
        this.redissonClient = redissonClient;
        this.loginMapper = loginMapper;
        this.studentMapper = studentMapper;
    }

    @Override
    public Result sendCode(UserRegisterOrLoginDTO phone) {
//        //1.首先找到用户 存不存在
//        UserVO userVO = loginMapper.selectOne(phone);
//        //2.判断用户存不存在
//        if (userVO != null){
//            log.info("用户存在:{}",userVO.getName());
//            //2.1 生成验证码
//            String code = CodeUtils.generateCode();
//            // 2.2 保存验证码 存入 redis
//            // 使用 Redisson 存储验证码，key 为 phone:code，过期时间 5 分钟
//            RBucket<String> bucket = redissonClient.getBucket(phone.getPhone() + ":code");
//            bucket.set(code, 5, TimeUnit.MINUTES);
//            log.info("验证码已发送并存储到 Redis");
//            return Result.sucessful(code);
//        }// 3.开始准备注册新用户
//
//        log.info("用户不存在，开始注册新用户");
//        userVO = new UserVO();
//        userVO.setPhone(phone.getPhone());
//        userVO.setName(CodeUtils.generateName());
//        userVO.setRoleId(1);
//
//        return Result.sucessful(userVO);
        // 1. 先查 redis 中验证码是否存在且未过期
        String redisKey = phone.getPhone() + ":code";
        RBucket<String> bucketQuery = redissonClient.getBucket(redisKey);

        if (bucketQuery.get() != null || bucketQuery.remainTimeToLive() > 0){
            log.info("验证码已存在且未过期，请勿重复发送，剩余有效期：{} 毫秒", bucketQuery.remainTimeToLive());
            return Result.fail("验证码已存在，请勿重复发送");
        }
        // 2 保存验证码 存入 redis
        String code = CodeUtils.generateCode();

        //  3 使用 Redisson 存储验证码，key 为 phone:code，过期时间 5 分钟
        RBucket<String> bucket = redissonClient.getBucket(phone.getPhone() + ":code");
        bucket.set(code, 5, TimeUnit.MINUTES);
        log.info("验证码已发送并存储到 Redis");
        return Result.sucessful(code);
    }

    /**
     *  用户登录手机号 验证码登录
     * @param userRegisterOrLoginDTO
     * @return
     */
    @Override
    public Result toLogin(UserRegisterOrLoginDTO userRegisterOrLoginDTO) {
        //1.首先校验验证码的格式
        String code = userRegisterOrLoginDTO.getCode();
        if (!code.matches("[0-9]{4}")){
            log.info("验证码格式错误");
            return Result.fail("验证码格式错误");
        }
        //2.校验验证码
        String redisKey = userRegisterOrLoginDTO.getPhone() + ":code";
        RBucket<String> bucket = redissonClient.getBucket(redisKey);
        if (bucket.get() == null || !bucket.get().equals(code)){
            log.info("验证码错误");
            return Result.fail("验证码错误");
        }
        //3.登录成功
        log.info("登录成功");
        //4.开始获取用户信息
        UserVO userVO = loginMapper.selectOne(userRegisterOrLoginDTO);
        if (userVO != null){
            log.info("用户存在:{}",userVO.getName());
            return Result.sucessful(userVO);
        }
        //5.用户不存在

        Student student = new Student();
        student.setName(CodeUtils.generateName());
        student.setPhone(userRegisterOrLoginDTO.getPhone());
        student.setRoleId(2);
        studentMapper.insert(student);
        BeanUtils.copyProperties(student,userVO);
        // TODO jwt
        return Result.successful(userVO,"新学生用户注册成功");
    }


}
