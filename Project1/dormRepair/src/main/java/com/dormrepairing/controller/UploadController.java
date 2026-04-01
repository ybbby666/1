package com.dormrepairing.controller;

import com.dormrepairing.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {
    @PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
        log.info("接收图片");
        String originalFilename=file.getOriginalFilename();
        String fileName = UUID.randomUUID().toString()+"."+originalFilename.substring(originalFilename.lastIndexOf("."));
        file.transferTo(new File("D:/images/"+fileName));
        Result result = Result.success(fileName);

        // 👇 加这一行日志！！！
        log.info("最终返回：{}", result);

        return result;
        //return Result.success(fileName);
    }
}
