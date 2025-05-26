package com.itheima.test;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {

        //创建对象
        GirlFriend gf = new GirlFriend();
        Scanner sc = new Scanner(System.in);

        while (true) {

            try {
                //键盘录入
                System.out.println("请输入姓名");
                String name = sc.nextLine();
                gf.setName(name);

                System.out.println("请输入年龄");
                String age = sc.nextLine();
                gf.setAge(Integer.parseInt(age));
            } catch (NumberFormatException e) {
                e.printStackTrace();
                continue;
            }catch (NameException e){
                e.printStackTrace();
                continue;
            }catch(AgeException e){
                e.printStackTrace();
                continue;
            }
            //运行到这里没报错 说明数据没问题
            break;
        }

        //打印信息
        System.out.println(gf);

        //对数据进行异常判断

    }
}
