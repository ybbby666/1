-- 删除旧表
DROP DATABASE IF EXISTS dormmenting;
CREATE DATABASE dormmenting;
USE dormmenting;

-- 创建用户表
CREATE TABLE user (
                      id INT PRIMARY KEY AUTO_INCREMENT,
                      account VARCHAR(20) UNIQUE NOT NULL,
                      password VARCHAR(100) NOT NULL,
                      role INT NOT NULL COMMENT '1-学生 2-管理员'
);

-- 创建报修单表（使用下划线命名）
CREATE TABLE repair_order (
                              id INT PRIMARY KEY AUTO_INCREMENT,
                              order_no VARCHAR(32) UNIQUE NOT NULL,
                              user_id INT NOT NULL,
                              equipment_type VARCHAR(20) NOT NULL,
                              description TEXT NOT NULL,
                              status INT DEFAULT 1 COMMENT '1-待处理 2-处理中 3-已完成 4-已取消',
                              FOREIGN KEY (user_id) REFERENCES user(id) ON DELETE CASCADE
);


