package com.itheima.a04oopextendsdemo4;

public class Yuangong {
    private String id;
    private String name;
    private double gongzi;


    public Yuangong() {
    }

    public Yuangong(String id, String name, double gongzi) {
        this.id = id;
        this.name = name;
        this.gongzi = gongzi;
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
     * @return gongzi
     */
    public double getGongzi() {
        return gongzi;
    }

    /**
     * 设置
     * @param gongzi
     */
    public void setGongzi(double gongzi) {
        this.gongzi = gongzi;
    }


    public void work() {
        System.out.println("员工在工作");
    }
    public void eat() {
        System.out.println("吃饭");
    }
}
