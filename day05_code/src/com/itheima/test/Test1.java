package com.itheima.test;

public class Test1 {
    public static void main(String[] args) {
        /*逢7过，报的数字是包含7或者是7的倍数
        找出1~100之间符合逢7过规则的数字
         */
        //思路：循环遍历找到符合要求的数字,在这个位置输出“过”，其余地方打印数字就好
        //循环
        for(int i=1;i<=100;i++){
            if(i%10==7||i/10==7){
                System.out.println("过");
                continue;
            }
            System.out.println(i);
        }
    }
}
