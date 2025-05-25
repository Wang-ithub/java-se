package com.itheima.a01mymap;

public class Student3 implements Comparable<Student3>{
    private String name;
    private int age;

    public Student3() {
    }

    public Student3(String name, int age) {
        this.name = name;
        this.age = age;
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

    public String toString() {
        return "Student3{name = " + name + ", age = " + age + "}";
    }

   @Override
    public int compareTo(Student3 o) {
                int temp=this.getAge()-o.getAge();
                temp = temp == 0 ? this.getName().compareTo(o.getName()) : temp;
                return temp;
    }
}
