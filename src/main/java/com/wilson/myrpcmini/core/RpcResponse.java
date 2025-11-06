package com.wilson.myrpcmini.core;

import java.io.Serializable;

/**
 * 远程调用响应模型，约定 result 与 error 互斥存在。
 */
public class RpcResponse implements Serializable {
    private Object result;
    private String error;

    public static RpcResponse ok(Object result) {
        RpcResponse r = new RpcResponse();
        r.result = result; return r;
    }
    public static RpcResponse error(String err) {
        RpcResponse r = new RpcResponse();
        r.error = err; return r;
    }
    public Object getResult() { return result; }
    public String getError() { return error; }
    public boolean isOk() { return error == null; }
}
