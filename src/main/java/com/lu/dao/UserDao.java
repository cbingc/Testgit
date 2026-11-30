package com.lu.dao;

import com.lu.entity.User;

import java.util.List;

/**
 * DAO 接口：由 mappers 目录下的 UserMapper.xml 提供实现
 */
public interface UserDao {

    /** 查询所有用户 */
    List<User> selectAll();

    /** 根据主键查询 */
    User selectById(Integer id);

    /** 新增用户 */
    int insert(User user);

    /** 修改用户 */
    int update(User user);

    /** 根据主键删除 */
    int delete(Integer id);

    /** 根据用户名和密码查询（用于登录验证），查不到返回 null */
    User selectByUsernameAndPassword(String username, String password);
}
