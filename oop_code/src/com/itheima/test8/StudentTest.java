package com.itheima.test8;

public class StudentTest {
    public static void main(String[] args) {
        /*定义一个长度为3的数组，数组存储1~3名学生对象作为初始数据，学生对象的学号，姓名各不相同。
        学生的属性：学号，姓名，年龄。
        要求1：再次添加一个学生对象，并在添加的时候进行学号的唯一性判断。
        要求2：添加完毕之后，遍历所有学生信息。
        要求3：通过id删除学生信息
        如果存在，则删除，如果不存在，则提示删除失败。
        要求4：删除完毕之后，遍历所有学生信息。
        要求5：查询数组id为“heima002”的学生，如果存在，则将他的年龄+1岁*/

        //定义数组
        Student[] arr = new Student[3];

        //创建学生对象
        Student stu1 = new Student(001, "张三", 20);
        Student stu2 = new Student(002, "李四", 19);
        Student stu3 = new Student(003, "王五", 21);

        //将对象放入数组
        arr[0] = stu1;
        arr[1] = stu2;
        arr[2] = stu3;

        //要求1：再次添加一个学生对象，并在添加的时候进行学号的唯一性判断。
        Student stu4 = new Student(004, "麻子", 22);

        //判断id是否存在
        //写一个判断id是否存在的方法
        boolean flag = containId(stu4.getId(), arr);
        //判断
        if (flag) {
            System.out.println("学号重复");
        } else {
            //不重复，但添加前要判断数组是否已经存满
            boolean flag1 = containMan(arr);
            if (flag1) {
                //满了
                //创建新数组
                Student[] newArr = creatNewArr(arr);
                //把stu4存入新数组
                newArr[newArr.length - 1] = stu4;
                //输出
                printArr(newArr);
            } else {
                //没满，直接添加
                //计算数组里面有几个元素
                int count = count(arr);
                arr[count] = stu4;
                //输出
                printArr(arr);
            }
        }


    }

    //写一个判断id是否存在的方法,存在返回true
    public static boolean containId(int id, Student[] arr) {
        //拿每一个学生对象的id进行比较
        //判断，如果为null就不比较
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (arr[i].getId() == id) {
                    return true;
                }
            }
        }
        return false;
    }

    //判断数组是否已经存满,存满返回true
    public static boolean containMan(Student[] arr) {
        //把数组里面每一个都拿出来判断是否为NULL
        for (int i = 0; i < arr.length; i++) {
            //判断
            if (arr[i] == null) {
                return false;
            }
        }
        return true;
    }

    //定义一个创建新数组的方法
    public static Student[] creatNewArr(Student[] arr) {
        //先创建一个新数组
        Student[] newArr = new Student[arr.length + 1];
        //循环遍历将旧数组放入新数组
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }
        return newArr;
    }

    //定义一个方法来计算数组有几个元素
    public static int count(Student[] arr) {
        //计数器
        int count = 0;
        //遍历
        for (int i = 0; i < arr.length; i++) {
            //判断
            if (arr[i] != null) {
                count++;
            }
        }
        return count;
    }

    //遍历输出数组的方法
    public static void printArr(Student[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                System.out.println(arr[i].getId() + " " + arr[i].getName() + " " + arr[i].getAge());
            }
        }
    }


}
