package com.itheima.a04objectdemo1;

public class Student extends Person {

    public Student() {
    }

    public Student(String name, int age) {
        super(name, age);
    }

//    /**
//     * 获取
//     * @return name
//     */
//    public String getName() {
//        return name;
//    }
//
//    /**
//     * 设置
//     * @param name
//     */
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    /**
//     * 获取
//     * @return age
//     */
//    public int getAge() {
//        return age;
//    }
//
//    /**
//     * 设置
//     * @param age
//     */
//    public void setAge(int age) {
//        this.age = age;
//    }

//    @Override
//    public String toString() {
//        return this.name + " " + this.age;
//    }

//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        Student student = (Student) o;
//        return this.getAge() == student.age && Objects.equals(name, student.name);
//    }

}
