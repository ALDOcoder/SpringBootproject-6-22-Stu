package com.zhoulin.common;

import com.zhoulin.utils.CodeUtils;
import org.junit.jupiter.api.Test;



public class CommonTest {

    @Test
    void CodeUtilsTest() {
        String code = CodeUtils.generateCode();
        System.out.println(code);
    }
}
