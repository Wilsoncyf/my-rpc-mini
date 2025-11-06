package com.wilson.myrpcmini.demo;

import com.wilson.myrpcmini.api.User;
import com.wilson.myrpcmini.api.UserService;

/**
 * 演示用的用户服务实现，直接拼装一个简易用户对象。
 */
public class UserServiceImpl implements UserService {
    @Override
    public User getUser(Integer id) {
        return new User(id, "Wilson-" + id);
    }
}
