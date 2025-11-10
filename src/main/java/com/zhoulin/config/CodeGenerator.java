package com.zhoulin.config;

import com.baomidou.mybatisplus.generator.AutoGenerator;
import com.baomidou.mybatisplus.generator.config.DataSourceConfig;
import com.baomidou.mybatisplus.generator.config.GlobalConfig;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.PackageConfig;
import com.baomidou.mybatisplus.generator.config.StrategyConfig;
import com.baomidou.mybatisplus.generator.config.TemplateConfig;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

import java.util.Collections;
import java.util.Scanner;

public class CodeGenerator{

    public static String scanner(String tip) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入" + tip + ":");
        if (scanner.hasNext()) {
            String ipt = scanner.next();
            if (!ipt.isEmpty()) {
                return ipt;
            }
        }
        throw new RuntimeException("输入为空，请重新输入");
    }

    public static void main(String[] args) {
        // 1. 数据源配置
        DataSourceConfig dataSourceConfig = new DataSourceConfig.Builder(
                "jdbc:mysql://localhost:3306/stu0623?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai",
                "root",
                "2314"
        ).build();

        // 2. 全局配置
        GlobalConfig globalConfig = new GlobalConfig.Builder()
                .outputDir(System.getProperty("user.dir") + "/src/main/java")
                .author("zhoulin")
                .disableOpenDir() // 不自动打开生成目录
                .build();

        // 3. 包配置 - 直接使用com.zhoulin下的固定包结构
        PackageConfig packageConfig = new PackageConfig.Builder()
                .parent("com.zhoulin")
                .controller("controller")
                .entity("entity")
                .mapper("mapper")
                .service("service")
                .serviceImpl("service.impl")
                // 设置XML文件生成路径：直接放在resources/mappers下
                .pathInfo(Collections.singletonMap(
                        OutputFile.xml,
                        System.getProperty("user.dir") + "/src/main/resources/mappers"
                ))
                .build();

        // 4. 策略配置 - 添加文件覆盖配置
        String tableNames = scanner("表名（多个用逗号分隔）");
        StrategyConfig strategyConfig = new StrategyConfig.Builder()
                .addInclude(tableNames.split(","))
                .addTablePrefix("t_")
                .entityBuilder()
                .naming(NamingStrategy.underline_to_camel)
                .columnNaming(NamingStrategy.underline_to_camel)
                .enableLombok()
                .enableFileOverride() // 实体类文件覆盖
                .mapperBuilder()
                .enableFileOverride() // Mapper文件覆盖
                .enableMapperAnnotation() // 启用@Mapper注解
                .serviceBuilder()
                .enableFileOverride() // Service文件覆盖
                .formatServiceFileName("%sService") // 自定义Service接口命名
                .formatServiceImplFileName("%sServiceImpl") // 自定义Service实现类命名
                .controllerBuilder()
                .enableRestStyle()
                .enableFileOverride() // Controller文件覆盖
                .enableHyphenStyle() // 使用连字符风格URL
                .build();

        // 5. 模板配置
        TemplateConfig templateConfig = new TemplateConfig.Builder().build();

        // 6. 创建并配置AutoGenerator
        AutoGenerator autoGenerator = new AutoGenerator(dataSourceConfig);
        autoGenerator.global(globalConfig);
        autoGenerator.packageInfo(packageConfig);
        autoGenerator.strategy(strategyConfig);
        autoGenerator.template(templateConfig);

        // 7. 执行生成
        autoGenerator.execute(new FreemarkerTemplateEngine());

        System.out.println("\n✅ 代码生成成功！");
        System.out.println("📁 Java文件路径: " + System.getProperty("user.dir") + "src/main/java/com/zhoulin/");
        System.out.println("📄 XML文件路径: " + System.getProperty("user.dir") + "src/main/resources/mappers");
    }
}