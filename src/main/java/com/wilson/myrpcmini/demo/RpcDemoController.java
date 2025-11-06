package com.wilson.myrpcmini.demo;

import com.wilson.myrpcmini.api.User;
import com.wilson.myrpcmini.api.UserService;
import com.wilson.myrpcmini.core.ProxyFactory;
import com.wilson.myrpcmini.core.RpcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 暴露 HTTP 接口演示客户端如何通过 RPC 获取远程用户数据。
 */
@RestController
public class RpcDemoController {

    @GetMapping("/rpc/hello")
    public Object hello(@RequestParam(defaultValue = "1") Integer id) throws Exception {
        RpcClient client = new RpcClient("127.0.0.1", 9090);
        ProxyFactory factory = new ProxyFactory(client);
        UserService userService = factory.createProxy(UserService.class);
        User u = userService.getUser(id);
        return u; // Spring 会序列化为 JSON 返回
    }
}
