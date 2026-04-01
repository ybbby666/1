package com.dormrepairing.mapper;

import com.dormrepairing.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Insert("insert into user(account,name,password,role,dorm_building,dorm_room)values (#{account},#{username},#{password},#{role},#{dormBuilding},#{dormRoom})")
    void insert(User user);

    @Select("SELECT * FROM user WHERE account = #{account}")
    User findByAccount(String account);


    @Select("select id,account,name,role from user where account=#{account} and password=#{password}")
    User findByAccountAndPassword(User user);

    @Select("select account,name,password,role,dorm_building,dorm_room from user where id =#{id}")
    User findById(Integer id);
}
