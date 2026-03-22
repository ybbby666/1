package com.dormRepairing;

import com.dormRepairing.mapper.RepairOrderMapper;
import com.dormRepairing.Util.DBUtil;
import org.apache.ibatis.session.SqlSession;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class RepairOrderService {
    private static String generateOrderNo() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        return "REP" + sdf.format(new Date());
    }//以时间做单号，可以不重复还可以便于后续修改更新时间

    public static boolean createRepairOrder(int userId, String equipmentType, String description) {
        SqlSession session = DBUtil.getSqlSession();
        try {
            RepairOrderMapper mapper = session.getMapper(RepairOrderMapper.class);

            RepairOrder order = new RepairOrder();
            order.setUserId(userId);
            order.setOrderNo(generateOrderNo());
            order.setEquipmentType(equipmentType);
            order.setDescription(description);
            order.setStatus(1);

            int result = mapper.insert(order);
            session.commit();
            return result > 0;
        } finally {
            session.close();
        }
    }

    public static List<RepairOrder> getUserRepairOrders(int userId) {
        SqlSession session = DBUtil.getSqlSession();
        try {
            RepairOrderMapper mapper = session.getMapper(RepairOrderMapper.class);
            return mapper.findByUserId(userId);
        } finally {
            session.close();
        }
    }

    public static boolean cancelRepairOrder(int orderId, int userId) {
        SqlSession session = DBUtil.getSqlSession();
        try {
            RepairOrderMapper mapper = session.getMapper(RepairOrderMapper.class);
            RepairOrder order = mapper.findById(orderId);

            if (order == null || order.getUserId() != userId) {
                System.out.println("报修单不存在！");
                return false;
            }

            if (order.getStatus() == 3) {
                System.out.println("已完成报修单无法取消！");
                return false;
            }

            int result = mapper.updateStatus(orderId, 4);
            session.commit();
            return result > 0;
        } finally {
            session.close();
        }
    }

    public static List<RepairOrder> getAllRepairOrders(Integer status) {
        SqlSession session = DBUtil.getSqlSession();
        try {
            RepairOrderMapper mapper = session.getMapper(RepairOrderMapper.class);
            return mapper.findAll(status);
        } finally {
            session.close();
        }
    }

    public static RepairOrder getRepairOrderDetail(int orderId) {
        SqlSession session = DBUtil.getSqlSession();
        try {
            RepairOrderMapper mapper = session.getMapper(RepairOrderMapper.class);
            return mapper.findById(orderId);
        } finally {
            session.close();
        }
    }

    public static boolean updateRepairOrderStatus(int orderId, int status) {
        SqlSession session = DBUtil.getSqlSession();
        try {
            RepairOrderMapper mapper = session.getMapper(RepairOrderMapper.class);
            int result = mapper.updateStatus(orderId, status);
            session.commit();
            return result > 0;
        } finally {
            session.close();
        }
    }

    public static boolean deleteRepairOrder(int orderId) {
        SqlSession session = DBUtil.getSqlSession();
        try {
            RepairOrderMapper mapper = session.getMapper(RepairOrderMapper.class);
            int result = mapper.deleteById(orderId);
            session.commit();
            return result > 0;
        } finally {
            session.close();
        }
    }

    public static String getStatusText(int status) {
        switch (status) {
            case 1: return "待处理";
            case 2: return "处理中";
            case 3: return "已完成";
            case 4: return "已取消";
            default: return "未知";
        }
    }
}