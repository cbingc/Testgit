package com.lu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 第一个 demo 的控制器
 * 访问地址：http://localhost:8802/getUser
 */
@RestController
public class UserController {

    /**
     * 以 Json 的方式返回一句话：SpringBoot 真香
     */
    @GetMapping("/getUser")
    public String getUser() {
        return "SpringBoot 真香";
    }
}
