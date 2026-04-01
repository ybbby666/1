package com.dormrepairing.service;

import com.dormrepairing.pojo.LoginInfo;
import com.dormrepairing.pojo.User;

public interface UserService {
    User addUsers(User user);

    LoginInfo login(User user);
}
