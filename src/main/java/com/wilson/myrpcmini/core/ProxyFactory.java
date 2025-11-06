package com.wilson.myrpcmini.core;

import java.lang.reflect.Proxy;

/**
 * 根据接口生成远程代理，将方法调用包装成 RpcRequest 交给客户端发送。
 */
public class ProxyFactory {
    private final RpcClient client;

    public ProxyFactory(RpcClient client) { this.client = client; }

    @SuppressWarnings("unchecked")
    public <T> T createProxy(Class<T> interfaceClass) {
        return (T) Proxy.newProxyInstance(
            interfaceClass.getClassLoader(),
            new Class<?>[]{interfaceClass},
            (proxy, method, args) -> {
                // 封装调用信息，确保方法签名与参数类型准确还原
                RpcRequest req = new RpcRequest(
                    interfaceClass.getName(),
                    method.getName(),
                    method.getParameterTypes(),
                    args
                );
                return client.invoke(req);
            }
        );
    }
}
