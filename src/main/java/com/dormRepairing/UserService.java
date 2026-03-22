package com.dormRepairing;

import com.dormRepairing.mapper.UserMapper;
import com.dormRepairing.Util.DBUtil;
import org.apache.ibatis.session.SqlSession;
import java.util.regex.Pattern;

public class UserService {

    public static boolean validateAccount(String account, int role) {
        if (role == 1) {
            return Pattern.matches("^(3125|3225)[0-9]{6}$", account);
        } else {
            return Pattern.matches("^(0025)[0-9]{6}$", account);
        }
    }

    public static boolean register(String account, String password, int role) {
        if (!validateAccount(account, role)) {
            System.out.println("账号格式错误！");
            return false;
        }

        SqlSession session = DBUtil.getSqlSession();
        try {
            UserMapper mapper = session.getMapper(UserMapper.class);

            User existUser = mapper.findByAccount(account);
            if (existUser != null) {
                System.out.println("账号已存在！");
                return false;
            }

            User user = new User();
            user.setAccount(account);
            user.setPassword(password);
            user.setRole(role);

            int result = mapper.insert(user);//插入影响的行数
            session.commit();
            return result > 0;
        } finally {
            session.close();
        }
    }

    public static User login(String account, String password) {
        SqlSession session = DBUtil.getSqlSession();
        try {
            UserMapper mapper = session.getMapper(UserMapper.class);
            User user = mapper.findByAccount(account);

            if (user != null && user.getPassword().equals(password)) {
                return user;
            }
            return null;
        } finally {
            session.close();
        }
    }

    public static boolean changePassword(int userId, String oldPassword, String newPassword) {
        SqlSession session = DBUtil.getSqlSession();
        try {
            UserMapper mapper = session.getMapper(UserMapper.class);
            User user = mapper.findById(userId);

            if (user == null || !user.getPassword().equals(oldPassword)) {
                System.out.println("原密码错误！");
                return false;
            }

            int result = mapper.updatePassword(userId, newPassword);
            session.commit();
            return result > 0;
        } finally {
            session.close();
        }
    }
}