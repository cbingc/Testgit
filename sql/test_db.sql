-- test_db 库表脚本（图书管理系统，仿照 CSDN 文章 147168806）
-- 如果本地已有 test_db 库，可不执行本脚本；用于快速重建环境

CREATE DATABASE IF NOT EXISTS test_db DEFAULT CHARACTER SET utf8mb4;

USE test_db;

-- 用户表（role：ADMIN 管理员，USER 普通用户）
CREATE TABLE IF NOT EXISTS t_user (
    id       INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    username VARCHAR(255) NOT NULL COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码',
    role     VARCHAR(255) NOT NULL COMMENT '角色'
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '用户表';

-- 图书表（status 是 varchar(1)：0=可借阅，1=借阅中）
CREATE TABLE IF NOT EXISTS bookmp (
    id     INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    name   VARCHAR(32)  NOT NULL COMMENT '图书名称',
    author VARCHAR(32)  NOT NULL COMMENT '图书作者',
    press  VARCHAR(32)  NOT NULL COMMENT '出版社',
    status VARCHAR(1)   NOT NULL DEFAULT '0' COMMENT '状态'
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '图书表';

-- 测试数据
INSERT INTO t_user (username, password, role)
VALUES ('admin', '123456', 'ADMIN'),
       ('zhangsan', '123456', 'USER');

INSERT INTO bookmp (name, author, press, status)
VALUES ('楚辞', '屈原', '中国文联出版社', '0'),
       ('纳兰词', '纳兰性德', '中国文联出版社', '1'),
       ('西游记', '吴承恩', '中国文联出版社', '0'),
       ('红楼梦', '曹雪芹', '人民文学出版社', '1');
