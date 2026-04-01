package com.dormrepairing.service.impl;


import com.dormrepairing.mapper.UserMapper;
import com.dormrepairing.pojo.LoginInfo;
import com.dormrepairing.pojo.User;
import com.dormrepairing.service.UserService;
import com.dormrepairing.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
@Slf4j

@Service
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }
    boolean validateAccount(String account,int role){
        if (account == null || account.isBlank()) {
            return false;
        }
        if(role==1){
            return Pattern.matches("^(3125|3225)\\d{6}$",account);
        }else {
            return Pattern.matches("^(0025)\\d{6}$",account);
        }
    }

    @Override
    public User addUsers(User user) {
            if(!validateAccount(user.getAccount(),user.getRole())){
                return null;
            }
            if(user.getRole()==1){
                if(user.getDormBuilding() == null ||user.getDormRoom()==null){
                    return null;
                }

            }

            User existUser = userMapper.findByAccount(user.getAccount());
            if (existUser != null) {
                return null;
            }
            userMapper.insert(user);
            return user;

        }

    @Override
    public LoginInfo login(User user) {
        User u=userMapper.findByAccountAndPassword(user);
        if(u!=null){
            log.info("登陆成功");
            Map<String,Object> claims = new HashMap<>();
            claims.put("id",u.getId());
            claims.put("role",u.getRole());
            claims.put("username",u.getUsername());
            claims.put("password",u.getPassword());


            String jwt=JwtUtils.generateJWT(claims);
            return new LoginInfo(u.getId(), u.getUsername(), u.getAccount(),jwt, u.getRole());
        }
        return null;


    }

}

