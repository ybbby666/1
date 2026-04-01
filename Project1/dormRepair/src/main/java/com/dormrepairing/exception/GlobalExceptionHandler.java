package com.dormrepairing.exception;

import com.dormrepairing.pojo.Result;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

// 全局异常统一拦截
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 捕获所有异常
    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
        e.printStackTrace(); // 后台打印日志
        return Result.error("服务器异常，请稍后重试");
    }

    // 捕获业务异常（可自定义）
    @ExceptionHandler(BusinessException.class)
    public Result handleBusinessException(BusinessException e) {
        return Result.error(e.getMessage());
    }

    // 捕获JWT异常
    @ExceptionHandler(io.jsonwebtoken.JwtException.class)
    public Result handleJwtException() {
        return Result.error("登录已过期或令牌无效");
    }
}
