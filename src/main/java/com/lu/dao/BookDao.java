package com.lu.dao;

import com.lu.entity.Book;

import java.util.List;

/**
 * 图书 DAO 接口：由 mappers 目录下的 BookMapper.xml 提供实现
 */
public interface BookDao {

    /** 查询所有图书 */
    List<Book> selectAll();

    /** 按名称/作者模糊查询（条件可为空，为空则不过滤） */
    List<Book> search(String name, String author);

    /** 根据主键查询 */
    Book selectById(Integer id);

    /** 新增图书（状态默认可借阅） */
    int insert(Book book);

    /** 修改图书状态（借阅/归还时使用） */
    int updateStatus(Integer id, Integer status);
}
