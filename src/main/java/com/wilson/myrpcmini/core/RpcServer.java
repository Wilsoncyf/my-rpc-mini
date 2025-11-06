package com.wilson.myrpcmini.core;

import java.io.*;
import java.lang.reflect.Method;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 最简 RPC 服务端，使用阻塞 ServerSocket 接收请求并通过反射调用实现类。
 */
public class RpcServer {
    private final int port;
    private volatile boolean running = true;
    private final Map<String, Object> serviceTable = new ConcurrentHashMap<>();

    public RpcServer(int port) { this.port = port; }

    public <T> void addService(Class<T> iface, T impl) {
        // 使用接口全限定名作为 key，确保客户端查找一致
        serviceTable.put(iface.getName(), impl);
    }

    public void start() throws Exception {
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("[RpcServer] listening on " + port);
            while (running) {
                try (Socket client = server.accept();
                     ObjectInputStream  ois = new ObjectInputStream(client.getInputStream());
                     ObjectOutputStream oos = new ObjectOutputStream(client.getOutputStream())) {

                    RpcRequest req = (RpcRequest) ois.readObject();
                    Object impl = serviceTable.get(req.getInterfaceName());
                    RpcResponse resp;

                    if (impl == null) {
                        resp = RpcResponse.error("No service: " + req.getInterfaceName());
                    } else {
                        try {
                            // 利用反射查找目标方法并执行
                            Method m = impl.getClass().getMethod(req.getMethodName(), req.getParamTypes());
                            Object ret = m.invoke(impl, req.getArgs());
                            resp = RpcResponse.ok(ret);
                        } catch (Throwable t) {
                            resp = RpcResponse.error(t.toString());
                        }
                    }
                    oos.writeObject(resp);
                    oos.flush();
                } catch (Throwable t) {
                    t.printStackTrace();
                }
            }
        }
    }

    public void stop() { running = false; }
}
