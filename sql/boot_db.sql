-- 库表准备脚本（文章：SpringBoot图文教程「基础篇上」）
-- 用 MySQL 客户端执行本脚本即可创建库、表和测试数据

CREATE DATABASE IF NOT EXISTS boot_db DEFAULT CHARACTER SET utf8mb4;

USE boot_db;

CREATE TABLE IF NOT EXISTS t_user (
    id       INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    username VARCHAR(50) NOT NULL COMMENT '用户名',
    password VARCHAR(50) NOT NULL COMMENT '密码'
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '用户表';

INSERT INTO t_user (username, password)
VALUES ('admin', '123456'),
       ('lucy', '888888'),
       ('tom', '666666');
