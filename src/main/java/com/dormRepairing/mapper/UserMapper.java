package com.dormRepairing.mapper;

import com.dormRepairing.User;

public interface UserMapper {
    int insert(User user);
    User findByAccount(String account);
    User findById(Integer id);
    int updatePassword(Integer id, String password);
}