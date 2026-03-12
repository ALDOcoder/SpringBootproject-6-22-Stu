package com.zhoulin.config;

import lombok.extern.slf4j.Slf4j;
import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class RedissonConfig {

    @Bean
    public RedissonClient redissonClient(){
        log.info("初始化注入===================RedisConfig");
        // 配置
        Config config = new Config();
        // 添加redis地址，这里添加了单点的地址，也可以使用config.useClusterServers()添加集群地址
        config.useSingleServer().setAddress("redis://192.168.31.156:6379")
                .setPassword("2314")
                .setDatabase(2)
                .setTimeout(5000);
        // 创建RedissonClient客户端对象
        return Redisson.create(config);
    }
}

