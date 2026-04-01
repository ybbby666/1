package com.dormrepairing.controller;

import com.dormrepairing.pojo.Result;
import com.dormrepairing.pojo.User;
import com.dormrepairing.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class loginController {
    @Autowired
    private UserService userService;
    @PostMapping("/login")
    public Result login(@RequestBody User user){
        log.info("登录:{}",user);
        com.dormrepairing.pojo.LoginInfo info =userService.login(user);
        if(info!=null){
            return Result.success(info);
        }
        return Result.error("用户名或密码错误");


    }
}
