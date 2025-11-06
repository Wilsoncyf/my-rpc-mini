package com.wilson.myrpcmini.core;

import java.io.*;
import java.net.Socket;

/**
 * 简单的阻塞式 RPC 客户端，负责建立 TCP 连接并传输请求/响应。
 */
public class RpcClient {
    private final String host;
    private final int port;

    public RpcClient(String host, int port) { this.host = host; this.port = port; }

    public Object invoke(RpcRequest req) throws Exception {
        try (Socket socket = new Socket(host, port)) {
            socket.setTcpNoDelay(true);
            try (ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
                 ObjectInputStream  ois = new ObjectInputStream(socket.getInputStream())) {
                // 将序列化后的请求发送给服务端
                oos.writeObject(req);
                oos.flush();
                RpcResponse resp = (RpcResponse) ois.readObject();
                // 根据响应标识判断调用是否成功
                if (resp.isOk()) return resp.getResult();
                throw new RuntimeException("RPC Error: " + resp.getError());
            }
        }
    }
}
