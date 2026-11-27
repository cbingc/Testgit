package com.lu;

import com.lu.dao.UserDao;
import com.lu.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * SpringBoot 测试：对 UserDao 的增删改查进行测试
 * 注意：运行前请先执行 sql/test_db.sql 准备好库表，并确认 application.properties 中的数据库密码
 */
@SpringBootTest
public class UserDaoTest {

    @Autowired
    private UserDao userDao;

    @Test
    public void testSelectAll() {
        List<User> users = userDao.selectAll();
        for (User user : users) {
            System.out.println(user);
        }
    }

    @Test
    public void testSelectById() {
        User user = userDao.selectById(1);
        System.out.println(user);
    }

    // @Test
    // public void testInsert() {
    //     User user = new User();
    //     user.setUsername("zhangsan");
    //     user.setPassword("111111");
    //     int rows = userDao.insert(user);
    //     System.out.println("新增了 " + rows + " 行数据，新记录 id = " + user.getId());
    // }

    @Test
    public void testUpdate() {
        User user = userDao.selectById(1);
        user.setPassword("999999");
        int rows = userDao.update(user);
        System.out.println("修改了 " + rows + " 行数据");
    }

    // @Test
    // public void testDelete() {
    //     int rows = userDao.delete(3);
    //     System.out.println("删除了 " + rows + " 行数据");
    // }
}
