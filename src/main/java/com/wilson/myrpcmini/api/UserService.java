package com.wilson.myrpcmini.api;

/**
 * 用户服务接口，客户端与服务端共享，定义远程调用契约。
 */
public interface UserService {
    User getUser(Integer id);
}
