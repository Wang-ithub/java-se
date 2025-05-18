package com.itheima.test;

public class Test13 {
    public static void main(String[] args) {
        /*给定两个以字符串形式表示的非负整数 num1 和 num2，
        返回 num1 和 num2 的乘积，它们的乘积也表示为字符串形式。
         */

        StringBuilder sb = new StringBuilder();

        String num1 = "111";
        String num2 = "8";

        // 将字符串转换为整数
        //可以先变成数组，再一个一个获取并运算成整数

        // 计算乘积
        int chengji=stringToInt(num1) * stringToInt(num2);
        System.out.println(sb.append(chengji));

        //数字再变成字符串

    }

    //将字符串转换为整数
    public static int stringToInt(String num) {
        //先变成数组，再一个一个获取并运算成整数
        char[] charArray = num.toCharArray();
        //循环遍历计算
        int result = 0;
        for (int i = 0; i < charArray.length; i++) {
            result=result*10+(charArray[i]-48);
        }
        return result;
    }
}
