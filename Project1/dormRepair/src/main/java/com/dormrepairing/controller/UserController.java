package com.dormrepairing.controller;

import com.dormrepairing.pojo.Result;
import com.dormrepairing.pojo.User;
import com.dormrepairing.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@Slf4j
@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/users")
    public Result addUser(@RequestBody User user) {
        log.info("新增用户");
        User newUser=userService.addUsers(user);
        if(newUser!=null){
            return Result.success();
        }
        else {
            return Result.error("注册失败，账号已存在或格式错误");
        }

    }


}
