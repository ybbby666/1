package com.dormrepairing.mapper;

import com.dormrepairing.pojo.RepairOrder;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RepairOrderMapper {
    @Select("select id,user_id,equipment_type,description,status,create_time,update_time,dorm_building,dorm_room,image from dormmenting.repair_order")
    List<RepairOrder> findAll();

    @Delete("delete from dormmenting.repair_order where id=#{id}")
    void deleteById(Integer id);

    @Insert("insert into dormmenting.repair_order(user_id, equipment_type, description,create_time,update_time,status,dorm_building,dorm_room,image) values (#{userId},#{equipmentType},#{description},#{createTime},#{updateTime},#{status},#{dormBuilding},#{dormRoom},#{image})")
    void insert(RepairOrder repairOrder);

    @Select("select id,user_id,equipment_type,description,status,create_time,update_time,dorm_building,dorm_room,image from dormmenting.repair_order where id =#{id}")
    RepairOrder getById(Integer id);

    @Update("update dormmenting.repair_order set status=#{status},update_time=#{updateTime} where id=#{id}")
    void updateById(RepairOrder repairOrder);

    @Select("select id,user_id,equipment_type,description,status,create_time,update_time,dorm_building,dorm_room,image from dormmenting.repair_order")
    RepairOrder getByUserName(String userName);

    @Select("select id,user_id,equipment_type,description,status,create_time,update_time,dorm_building,dorm_room,image from dormmenting.repair_order where user_id=#{userId}")
    List<RepairOrder> findByUserId(Integer userId);
    //动态sql语句
    @Select("select id,user_id,equipment_type,description,status,create_time,update_time,dorm_building,dorm_room,image from dormmenting.repair_order where ifnull(#{status}, -1) = -1 or status = #{status}")
    List<RepairOrder> findAdminList(Integer status);

    @Delete("update dormmenting.repair_order set status=3 where id=#{id} and user_id=#{userId}")
    void cancelOrder(Integer id, Integer userId);
}
