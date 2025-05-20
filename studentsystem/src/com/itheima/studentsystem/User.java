package com.itheima.studentsystem;

public class User {
    private String name;
    private String password;
    private String id;
    private String phoneId;

    public User() {
    }

    public User(String name, String password, String id, String phoneId) {
        this.name = name;
        this.password = password;
        this.id = id;
        this.phoneId = phoneId;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * 设置
     * @param password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * 获取
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     * 设置
     * @param id
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * 获取
     * @return phoneId
     */
    public String getPhoneId() {
        return phoneId;
    }

    /**
     * 设置
     * @param phoneId
     */
    public void setPhoneId(String phoneId) {
        this.phoneId = phoneId;
    }

}
