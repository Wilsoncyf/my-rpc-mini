package com.wilson.myrpcmini.core;

import java.io.Serializable;

/**
 * 远程调用请求载体，包含接口名、方法名、参数类型与实参列表。
 */
public class RpcRequest implements Serializable {
    private String interfaceName;
    private String methodName;
    private Class<?>[] paramTypes;
    private Object[] args;

    public RpcRequest() {}
    public RpcRequest(String interfaceName, String methodName, Class<?>[] paramTypes, Object[] args) {
        this.interfaceName = interfaceName;
        this.methodName = methodName;
        this.paramTypes = paramTypes;
        this.args = args;
    }
    public String getInterfaceName() { return interfaceName; }
    public String getMethodName() { return methodName; }
    public Class<?>[] getParamTypes() { return paramTypes; }
    public Object[] getArgs() { return args; }
}
