package com.wilson.myrpcmini;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 应用入口，启动嵌入式 Spring Boot 服务并加载 RPC 演示组件。
 */
@SpringBootApplication
public class MyRpcMiniApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyRpcMiniApplication.class, args);
    }

}
