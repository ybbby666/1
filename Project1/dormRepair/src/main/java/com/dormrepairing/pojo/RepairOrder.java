package com.dormrepairing.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RepairOrder {
    private Integer id;
    private String equipmentType;
    private String description;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String image;
    // 非数据库字段，用于关联查询
    private String userId;
    private String dormBuilding;
    private String dormRoom;
}
