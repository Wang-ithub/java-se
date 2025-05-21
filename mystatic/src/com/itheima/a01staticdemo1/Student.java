package com.itheima.a01staticdemo1;

public class Student {
    private String name;
    private int age;
    private String gender;
    public static String school;


    public Student() {
    }

    public Student(String name, int age, String gender, String school) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.school = school;
    }

    /**
     * 获取
     * @return school
     */
    public static String getSchool() {
        return school;
    }

    /**
     * 设置
     * @param school
     */
    public static void setSchool(String school) {
        Student.school = school;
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
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * 获取
     * @return gender
     */
    public String getGender() {
        return gender;
    }

    /**
     * 设置
     * @param gender
     */
    public void setGender(String gender) {
        this.gender = gender;
    }

    public void show(){
        System.out.println("姓名：" + name + ",年龄：" + age + ",性别：" + gender + ",学校：" + school);
    }

}
