package com.lu.controller;

import com.lu.dao.BookDao;
import com.lu.entity.Book;
import com.lu.entity.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 图书控制器（仿照文章 BookController，数据来源改为数据库 bookmp 表）
 * 功能：查询所有图书 / 按条件搜索 / 新增(管理员) / 借阅 / 归还
 */
@Controller
@RequestMapping("book")
public class BookController {

    private final BookDao bookDao;

    public BookController(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    /** 未登录时统一跳回登录页 */
    private boolean notLogin(HttpSession session) {
        return session.getAttribute("user") == null;
    }

    /**
     * 查询所有图书
     */
    @GetMapping("list")
    public String listBooks(Model model, HttpSession session) {
        if (notLogin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("books", bookDao.selectAll());
        return "books";
    }

    /**
     * 按条件搜索图书（名称、作者，条件可为空）
     */
    @PostMapping("search")
    public String searchBooks(@RequestParam(required = false) String name,
                              @RequestParam(required = false) String author,
                              Model model,
                              HttpSession session) {
        if (notLogin(session)) {
            return "redirect:/login";
        }
        List<Book> books = bookDao.search(name, author);
        model.addAttribute("books", books);
        model.addAttribute("searchName", name);
        model.addAttribute("searchAuthor", author);
        return "books";
    }

    /**
     * 新增图书
     */
    @PostMapping("add")
    public String addBook(@RequestParam String name,
                          @RequestParam String author,
                          @RequestParam String press,
                          HttpSession session) {
        if (notLogin(session)) {
            return "redirect:/login";
        }
        User user = (User) session.getAttribute("user");
        // 只有管理员可以新增
        if (!"ADMIN".equals(user.getRole())) {
            return "redirect:/book/list";
        }
        Book book = new Book();
        book.setName(name);
        book.setAuthor(author);
        book.setPress(press);
        bookDao.insert(book);
        return "redirect:/book/list";
    }

    /**
     * 借阅图书（带日志）：状态 0（可借阅）-> 1（借阅中）
     */
    @PostMapping("borrow/{id}")
    @ResponseBody
    public String borrowBook(@PathVariable Integer id, HttpSession session) {
        if (notLogin(session)) {
            return "未登录";
        }
        Book book = bookDao.selectById(id);
        if (book != null && book.getStatus() == 0) {
            bookDao.updateStatus(id, 1);
            System.out.printf("[%s] 借阅成功 - 图书ID: %d, 书名: %s%n",
                    LocalDateTime.now(), id, book.getName());
            return "success";
        }
        return "借阅失败：图书不存在或不是可借阅状态";
    }

    /**
     * 归还图书（带日志）：状态 1（借阅中）-> 0（可借阅）
     */
    @PostMapping("return/{id}")
    @ResponseBody
    public String returnBook(@PathVariable Integer id, HttpSession session) {
        if (notLogin(session)) {
            return "未登录";
        }
        Book book = bookDao.selectById(id);
        if (book != null && book.getStatus() == 1) {
            bookDao.updateStatus(id, 0);
            System.out.printf("[%s] 归还成功 - 图书ID: %d, 书名: %s%n",
                    LocalDateTime.now(), id, book.getName());
            return "success";
        }
        return "归还失败：图书不存在或不是借阅中状态";
    }
}
