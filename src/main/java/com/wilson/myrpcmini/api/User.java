package com.wilson.myrpcmini.api;

import java.io.Serializable;

/**
 * RPC 交互中传输的用户数据对象，需要保持可序列化。
 */
public class User implements Serializable {
    private Integer id;
    private String name;

    public User() {}
    public User(Integer id, String name) { this.id = id; this.name = name; }
    public Integer getId() { return id; }
    public String getName() { return name; }
    public void setId(Integer id) { this.id = id; }
    public void setName(String name) { this.name = name; }

    @Override public String toString() {
        return "User{id=" + id + ", name='" + name + "'}";
    }
}
