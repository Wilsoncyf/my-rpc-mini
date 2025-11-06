package com.wilson.myrpcmini.demo;

import com.wilson.myrpcmini.api.UserService;
import com.wilson.myrpcmini.core.RpcServer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Spring Boot 启动后自动拉起 RPC Server，方便本地演示和调试。
 */
@Component
public class RpcServerRunner implements CommandLineRunner {

    @Override
    public void run(String... args) {
        new Thread(() -> {
            try {
                // 使用守护线程以免阻塞 Spring Boot 主线程
                RpcServer server = new RpcServer(9090);
                server.addService(UserService.class, new UserServiceImpl());
                server.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, "rpc-server-thread").start();
    }
}
