package com.lu;

import com.lu.dao.BookDao;
import com.lu.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * SpringBoot 测试：对 BookDao 的增删改查进行测试
 * 运行前提：test_db 库中有 bookmp 表，并设置好数据库密码（见 application.properties 说明）
 */
@SpringBootTest
public class BookDaoTest {

    @Autowired
    private BookDao bookDao;

    @Test
    public void testSelectAll() {
        List<Book> books = bookDao.selectAll();
        for (Book book : books) {
            System.out.println(book);
        }
    }

    @Test
    public void testSearch() {
        // 按名称模糊查询
        List<Book> byName = bookDao.search("红楼", null);
        System.out.println("按名称搜索结果：");
        byName.forEach(System.out::println);

        // 按作者模糊查询
        List<Book> byAuthor = bookDao.search(null, "屈原");
        System.out.println("按作者搜索结果：");
        byAuthor.forEach(System.out::println);
    }

    @Test
    public void testInsert() {
        Book book = new Book();
        book.setName("水浒传");
        book.setAuthor("施耐庵");
        book.setPress("人民文学出版社");
        int rows = bookDao.insert(book);
        System.out.println("新增了 " + rows + " 行数据，新记录 id = " + book.getId());
    }

    @Test
    public void testBorrowAndReturn() {
        // 模拟借阅：状态改为 1
        int borrowRows = bookDao.updateStatus(1, 1);
        System.out.println("借阅（状态改为1）：影响 " + borrowRows + " 行");

        // 模拟归还：状态改回 0
        int returnRows = bookDao.updateStatus(1, 0);
        System.out.println("归还（状态改回0）：影响 " + returnRows + " 行");
    }
}
