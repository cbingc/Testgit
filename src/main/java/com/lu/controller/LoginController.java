package com.lu.controller;

import com.lu.dao.UserDao;
import com.lu.entity.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 登录控制器
 * 原文章中是直接在 listBooks 里手动往 session 放一个 User；
 * 因为数据库 t_user 表有 username/password/role 字段，这里实现真实的登录验证（允许的不同之一）
 */
@Controller
public class LoginController {

    private final UserDao userDao;

    public LoginController(UserDao userDao) {
        this.userDao = userDao;
    }

    /** 登录页面 */
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    /** 登录验证 */
    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session,
                          Model model) {
        User user = userDao.selectByUsernameAndPassword(username, password);
        if (user == null) {
            // 登录失败：回到登录页并提示
            model.addAttribute("error", "用户名或密码错误");
            return "login";
        }
        // 登录成功：用户信息放进 session，页面据此显示角色对应的按钮
        session.setAttribute("user", user);
        return "redirect:/book/list";
    }

    /** 退出登录 */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
