package com.zhoulin;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
//@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class LogTest {
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    @Test
    public void testLog() {

        logger.error("用户为绑定就开始缴费");
    }


}
