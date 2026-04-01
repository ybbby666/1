package com.dormrepairing.exception;

// 自定义业务异常类
public class BusinessException extends RuntimeException {
    // 构造方法：传入异常提示信息
    public BusinessException(String message) {
        super(message);
    }
}
