package com.dormrepairing.controller;

import com.dormrepairing.mapper.UserMapper;
import com.dormrepairing.pojo.RepairOrder;
import com.dormrepairing.pojo.Result;
import com.dormrepairing.pojo.User;
import com.dormrepairing.service.RepairOrderService;
import com.dormrepairing.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
public class RepairOrderController {
    @Autowired
    private RepairOrderService repairOrderService;
    @GetMapping("/repairOrders")
    public Result list(HttpServletRequest request,@RequestParam(required = false) Integer status) {
        String token = request.getHeader("token");
        Claims claims = JwtUtils.parseToken(token);
        Integer role = (Integer) claims.get("role");
        Integer userId = (Integer) claims.get("id");
        List<RepairOrder> repairOrderList;
        if (role == null) {
            return Result.error("登录信息无效，请重新登录");
        }
        if(role==1){
            log.info("查询当前学生的保修单");
            repairOrderList=repairOrderService.findByUserId(userId);

        }
        else {
            log.info("查看所有报修单");
            repairOrderList=repairOrderService.findAdminList(status);
        }
        return Result.success(repairOrderList);

    }
   /*
    @DeleteMapping("/repairOrders")
    public Result deleteById(Integer id){
        log.info("根据Id删除订单"+id);
        repairOrderService.deleteById(id);



        return  Result.success();
    }

    */
    @PostMapping("/repairOrders")
    public Result add(@RequestBody RepairOrder repairOrder,HttpServletRequest request){
        String token = request.getHeader("token");
        Claims claims = JwtUtils.parseToken(token);
        Integer userId = (Integer) claims.get("id");


        repairOrder.setUserId(String.valueOf(userId));

        log.info("新增报修单："+repairOrder);
        repairOrderService.add(repairOrder, userId);
        return  Result.success();
    }
    @GetMapping("/repairOrders/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("根据id查询报修单:"+id);
        RepairOrder repairOrder=repairOrderService.getById(id);
        return Result.success(repairOrder);
    }
    @PutMapping ("/repairOrders")
    public Result updateById(@RequestBody RepairOrder repairOrder){
        log.info("修改报修单"+repairOrder);
        repairOrderService.updateById(repairOrder);
        return   Result.success();

    }
    @DeleteMapping("/repairOrders/{id}")
    public Result delete(@PathVariable Integer id, HttpServletRequest request) {
        // 1. 从 token 拿用户信息
        String token = request.getHeader("token");
        Claims claims = JwtUtils.parseToken(token);
        Integer userId = (Integer) claims.get("id");
        Integer role = (Integer) claims.get("role");

        // 2. 角色=1（学生）→ 只能取消自己的
        if (role == 1) {
            log.info("学生{}取消报修单：{}", userId, id);
            repairOrderService.cancelOrder(id, userId);
        }
        // 3. 角色=0（管理员/维修员）→ 直接删除
        else {
            log.info("管理员删除报修单：{}", id);
            repairOrderService.deleteById(id);
        }

        return Result.success();
    }
}
