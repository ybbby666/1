package com.dormrepairing.service.impl;

import com.dormrepairing.mapper.RepairOrderMapper;
import com.dormrepairing.mapper.UserMapper;
import com.dormrepairing.pojo.RepairOrder;
import com.dormrepairing.pojo.User;
import com.dormrepairing.service.RepairOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RepairOrderServiceImpl implements RepairOrderService {
    @Autowired
    private RepairOrderMapper repairOrderMapper;
    @Autowired
    private UserMapper userMapper;

    @Override
    public List<RepairOrder> findAll() {
        return repairOrderMapper.findAll();
    }

    @Override
    public void deleteById(Integer id) {
        repairOrderMapper.deleteById(id);

    }



    @Override
    public void add(RepairOrder repairOrder, Integer userId) {

        repairOrder.setCreateTime(LocalDateTime.now());
        repairOrder.setUpdateTime(LocalDateTime.now());
        repairOrder.setStatus(1);
        User user=userMapper.findById(userId);
        System.out.println("用户宿舍：" + user.getDormBuilding() + " " + user.getDormRoom());
        repairOrder.setDormBuilding(user.getDormBuilding());
        repairOrder.setDormRoom(user.getDormRoom());




        repairOrderMapper.insert(repairOrder);
    }

    @Override
    public RepairOrder getById(Integer id) {
        return repairOrderMapper.getById(id);
    }

    @Override
    public void updateById(RepairOrder repairOrder) {
        repairOrder.setUpdateTime(LocalDateTime.now());
        repairOrderMapper.updateById(repairOrder);
    }

    @Override
    public RepairOrder findByUserName(String userName) {
        return repairOrderMapper.getByUserName(userName);
    }

    @Override
    public List<RepairOrder> findByUserId(Integer userId) {
        return repairOrderMapper.findByUserId(userId);
    }

    @Override
    public List<RepairOrder> findAdminList(Integer status) {
        return repairOrderMapper.findAdminList(status);
    }

    @Override
    public void cancelOrder(Integer id, Integer userId) {
        repairOrderMapper.cancelOrder(id,userId);
    }

}
