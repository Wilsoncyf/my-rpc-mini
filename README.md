# my-rpc-mini

my-rpc-mini 是一个基于 Spring Boot 的极简 RPC 示例项目，演示如何通过 Java 原生序列化在客户端与服务端之间传输请求与响应，并通过动态代理简化接口调用。

## 功能特点
- **轻量级实现**：仅依赖标准库和少量 Spring Boot 组件即可运行。
- **接口契约共享**：客户端与服务端通过共享 `api` 包下的接口和模型保证类型安全。
- **演示友好**：提供简单的 REST 控制器，方便通过浏览器或 curl 触发 RPC 调用。

## 快速开始
```bash
# 构建项目
mvn clean package

# 启动应用（包含嵌入式 RPC Server）
mvn spring-boot:run

# 访问演示接口
curl "http://localhost:8080/rpc/hello?id=1"
```

## 项目结构
```
src/main/java/com/wilson/myrpcmini
├── api        # 对外暴露的接口与数据模型
├── core       # RPC 客户端/服务端核心逻辑
├── demo       # Spring Boot 启动器与示例控制器
└── MyRpcMiniApplication.java
```

## 开发说明
- 代码使用 Java 17，建议搭配 Maven 3.9+。
- RPC 服务端默认监听 9090 端口，可在 `RpcServerRunner` 中修改。
- 建议在新增接口时同步提供实现类与必要的单元测试。

## 许可
本项目仅用于学习演示，可根据需要自由修改与扩展。
