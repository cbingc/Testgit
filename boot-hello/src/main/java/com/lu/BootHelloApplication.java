package com.lu;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 启动类
 * 1.位置：主包下面，和子包同级
 * 2.需要 @SpringBootApplication 注解
 * 3.需要扫描 dao 接口所在的包（Mybatis 整合）
 */
@SpringBootApplication
@MapperScan("com.lu.dao")
public class BootHelloApplication {

	public static void main(String[] args) {
		SpringApplication.run(BootHelloApplication.class, args);
	}

}
