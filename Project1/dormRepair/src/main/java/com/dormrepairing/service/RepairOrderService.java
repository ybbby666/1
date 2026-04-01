package com.dormrepairing.service;

import com.dormrepairing.pojo.RepairOrder;

import java.util.List;

public interface RepairOrderService {
    List<RepairOrder> findAll();

    void deleteById(Integer id);




    void add(RepairOrder repairOrder, Integer userId);

    RepairOrder getById(Integer id);

    void updateById(RepairOrder repairOrder);

    RepairOrder findByUserName(String userName);

    List<RepairOrder> findByUserId(Integer userId);

    List<RepairOrder> findAdminList(Integer status);

    void cancelOrder(Integer id, Integer userId);
}
