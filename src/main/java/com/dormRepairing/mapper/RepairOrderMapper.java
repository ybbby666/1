package com.dormRepairing.mapper;

import com.dormRepairing.RepairOrder;
import java.util.List;

public interface RepairOrderMapper {
    int insert(RepairOrder order);
    RepairOrder findById(Integer id);
    List<RepairOrder> findByUserId(Integer userId);
    List<RepairOrder> findAll(Integer status);
    int updateStatus(Integer id, Integer status);
    int deleteById(Integer id);
}