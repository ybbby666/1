package com.dormRepairing;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static User currentUser = null;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            if (currentUser == null) {
                showLoginMenu();
            } else {
                if (currentUser.getRole() == 1) {
                    showStudentMenu();
                } else {
                    showAdminMenu();
                }
            }
        }
    }

    private static void showLoginMenu() {
        System.out.println("\n===========================");
        System.out.println("🏠 宿舍报修管理系统");
        System.out.println("===========================");
        System.out.println("1. 登录");
        System.out.println("2. 注册");
        System.out.println("3. 退出");
        System.out.print("请选择：");

        int choice = scanner.nextInt();
        scanner.nextLine();


        switch (choice) {
            case 1: login(); break;
            case 2: register(); break;
            case 3: System.exit(0);
            default: System.out.println("无效选择！");
        }
    }

    private static void login() {
        System.out.println("\n===== 登录 =====");
        System.out.print("账号：");
        String account = scanner.nextLine();
        System.out.print("密码：");
        String password = scanner.nextLine();

        User user = UserService.login(account, password);
        if (user != null) {
            currentUser = user;
            System.out.println("登录成功！角色：" + (user.getRole() == 1 ? "学生" : "管理员"));
        } else {
            System.out.println("登录失败！");
        }
    }

    private static void register() {
        System.out.println("\n===== 注册 =====");
        System.out.print("角色（1-学生 2-管理员）：");
        int role = scanner.nextInt();
        scanner.nextLine();
        System.out.print("账号：");
        String account = scanner.nextLine();
        System.out.print("密码：");
        String password = scanner.nextLine();
        System.out.print("确认密码：");
        String confirm = scanner.nextLine();

        if (!password.equals(confirm)) {
            System.out.println("密码不一致！");
            return;
        }

        if (UserService.register(account, password, role)) {
            System.out.println("注册成功！");
        }
    }

    private static void showStudentMenu() {
        System.out.println("\n===== 学生菜单 =====");
        System.out.println("1. 创建报修单");
        System.out.println("2. 查看我的报修");
        System.out.println("3. 取消报修单");
        System.out.println("4. 修改密码");
        System.out.println("5. 退出登录");
        System.out.print("请选择：");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1: createOrder(); break;
            case 2: viewOrders(); break;
            case 3: cancelOrder(); break;
            case 4: changePassword(); break;
            case 5: currentUser = null; break;
            default: System.out.println("无效选择！");
        }
    }

    private static void createOrder() {
        System.out.println("\n===== 创建报修单 =====");
        System.out.println("设备类型：1.水龙头 2.电灯 3.空调 4.热水器 5.其他");
        System.out.print("选择：");
        int type = scanner.nextInt();
        scanner.nextLine();
        String[] types = {"", "水龙头", "电灯", "空调", "热水器", "其他"};
        String equipmentType = types[type];

        System.out.print("问题描述：");
        String description = scanner.nextLine();

        if (RepairOrderService.createRepairOrder(currentUser.getId(), equipmentType, description)) {
            System.out.println("报修单创建成功！");
        } else {
            System.out.println("创建失败！");
        }
    }

    private static void viewOrders() {
        List<RepairOrder> orders = RepairOrderService.getUserRepairOrders(currentUser.getId());

        if (orders.isEmpty()) {
            System.out.println("暂无报修记录！");
            return;
        }

        System.out.println("\n===== 我的报修记录 =====");
        for (RepairOrder order : orders) {
            System.out.println("ID：" + order.getId());
            System.out.println("单号：" + order.getOrderNo());
            System.out.println("设备：" + order.getEquipmentType());




            System.out.println("描述：" + order.getDescription());
            System.out.println("状态：" + RepairOrderService.getStatusText(order.getStatus()));
            System.out.println("------------------------");
        }
    }

    private static void cancelOrder() {
        System.out.print("请输入报修单ID：");
        int orderId = scanner.nextInt();
        scanner.nextLine();
        if (RepairOrderService.cancelRepairOrder(orderId, currentUser.getId())) {
            System.out.println("取消成功！");
        } else {
            System.out.println("取消失败！");
        }
    }

    private static void changePassword() {
        System.out.print("原密码：");
        String oldPwd = scanner.nextLine();
        System.out.print("新密码：");
        String newPwd = scanner.nextLine();
        System.out.print("确认密码：");
        String confirm = scanner.nextLine();

        if (!newPwd.equals(confirm)) {
            System.out.println("密码不一致！");
            return;
        }

        if (UserService.changePassword(currentUser.getId(), oldPwd, newPwd)) {
            System.out.println("修改成功！");
        }
    }

    private static void showAdminMenu() {
        System.out.println("\n===== 管理员菜单 =====");
        System.out.println("1. 查看所有报修单");
        System.out.println("2. 查看报修单详情");
        System.out.println("3. 修改报修单状态");
        System.out.println("4. 删除报修单");
        System.out.println("5. 修改密码");
        System.out.println("6. 退出登录");
        System.out.print("请选择：");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1: viewAllOrders(); break;
            case 2: viewOrderDetail(); break;
            case 3: updateOrderStatus(); break;
            case 4: deleteOrder(); break;
            case 5: changePassword(); break;
            case 6: currentUser = null; break;
            default: System.out.println("无效选择！");
        }
    }

    private static void viewAllOrders() {
        System.out.println("\n筛选状态：1.待处理 2.处理中 3.已完成 4.已取消 0.全部");
        System.out.print("选择：");
        int status = scanner.nextInt();
        scanner.nextLine();

        List<RepairOrder> orders = RepairOrderService.getAllRepairOrders(status == 0 ? null : status);

        if (orders.isEmpty()) {
            System.out.println("暂无报修单！");
            return;
        }

        System.out.println("\n===== 报修单列表 =====");
        for (RepairOrder order : orders) {
            System.out.println("ID:" + order.getId() + " | 单号:" + order.getOrderNo() +
                    " | 用户:" + (order.getUserName() != null ? order.getUserName() : "未知") +
                    " | 状态:" + RepairOrderService.getStatusText(order.getStatus()));
        }
    }

    private static void viewOrderDetail() {
        System.out.print("请输入报修单ID：");
        int orderId = scanner.nextInt();
        scanner.nextLine();
        RepairOrder order = RepairOrderService.getRepairOrderDetail(orderId);

        if (order == null) {
            System.out.println("报修单不存在！");
            return;
        }

        System.out.println("\n===== 报修单详情 =====");
        System.out.println("单号：" + order.getOrderNo());
        System.out.println("用户ID：" + order.getUserId());
        System.out.println("设备：" + order.getEquipmentType());
        System.out.println("描述：" + order.getDescription());
        System.out.println("状态：" + RepairOrderService.getStatusText(order.getStatus()));

    }

    private static void updateOrderStatus() {
        System.out.print("请输入报修单ID：");
        int orderId = scanner.nextInt();
        scanner.nextLine();
        System.out.println("状态：1.待处理 2.处理中 3.已完成");
        System.out.print("选择：");
        int status= scanner.nextInt();
        scanner.nextLine();

        if (RepairOrderService.updateRepairOrderStatus(orderId, status)) {
            System.out.println("修改成功！");
        } else {
            System.out.println("修改失败！");
        }
    }

    private static void deleteOrder() {
        System.out.print("请输入报修单ID：");
        int orderId = scanner.nextInt();
        scanner.nextLine();
        if (RepairOrderService.deleteRepairOrder(orderId)) {
            System.out.println("删除成功！");
        } else {
            System.out.println("删除失败！");
        }
    }
}