package com.itheima.test;

public class Test14 {
    public static void main(String[] args) {
        /*给你一个字符串s，由若干单词组成，单词前后用一些空格字符隔开。
        返回字符串中最后一个单词的长度。
        单词是指仅由字母组成、不包含任何空格字符的最大子字符串。*/

        //倒着遍历，遇到空格就停止
        String str = "abc d sa dewwe eweasq";

        //先变成数组
        char[] charArray = str.toCharArray();

        int count = 0;

        //倒着遍历
        for (int i = charArray.length-1; i >= 0; i--) {
            //判断是否为空格
            if(charArray[i] == ' '){
                break;
            }
            count++;
        }
        System.out.println(count);
    }
}
