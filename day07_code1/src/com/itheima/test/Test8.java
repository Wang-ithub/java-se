package com.itheima.test;

import java.util.Random;
import java.util.Scanner;

public class Test8 {
    public static void main(String[] args) {
        /*双色球系统
        6个红球1~33
        1个篮球1~16
        每一种数量的红蓝组合都对应着不同的奖金
        */
        //定义一个数组用来存放中奖号码
        int[] arr = new int[7];
        //先随机中奖号码并放入数组
        getNumber(arr);
        //遍历输出看下
        printArr(arr);
        //创建数组用于存放彩民输入的中奖号码
        int[] caiMinArray = new int[7];
        //彩民录入号码
        getCaiMinNumber(caiMinArray);
        //看下录入情况
        printArr(caiMinArray);

        //看是否中奖，中什么奖
        //计算红球一样个数
        int countRed = countRed(arr, caiMinArray);
        //计算蓝球一样个数
        int countBlue = countBlue(arr, caiMinArray);
        //判断是否中奖，中什么奖
        getMoney(countRed, countBlue);
    }

    //创建随机中奖号码并放入数组
    public static void getNumber(int[] arr) {
        /*6个红球1~33
        1个篮球1~16*/
        //随机号码
        Random r = new Random();
        //循环生成6个
        for (int i = 0; i < 6; ) {
            //随机红球号码
            int randRedNumber = r.nextInt(33) + 1;
            //判断是否重复
            boolean flag = contains(arr, randRedNumber);
            //不重复就放入数组，否则继续随机下去
            if (!flag) {
                //不重复就把随机号码放入奖池
                arr[i] = randRedNumber;
                //并随机下一个奖池位置的号码
                i++;
            }
        }
        //随机蓝球号码1个
        int randBlueNumber = r.nextInt(16) + 1;
        //放入奖池
        arr[arr.length - 1] = randBlueNumber;
    }

    //判断是否重复，重复返回true，不重复返回false
    public static boolean contains(int[] arr, int num) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                return true;
            }
        }
        return false;
    }

    //键盘录入彩民号码
    public static void getCaiMinNumber(int[] caiMinArray) {
        //彩民输入中奖号码
        Scanner sc = new Scanner(System.in);
        //循环录入
        for (int i = 0; i < 7;) {
            //提示用户输入号码
            System.out.print("请输入第" + (i + 1) + "个号码");
            //定义变量接收键盘录入号码
            int num = sc.nextInt();
            //判断是否输入非法数据
            if(i<6){
                if (num >= 1 && num <= 33) {
                    //先判断一下是否和前面输入重复了
                    boolean flag = contains(caiMinArray, num);
                    if (flag) {
                        System.out.println("重复输入，请重新输入");
                    }else {
                        //将号码放入彩民数组
                        caiMinArray[i] = num;
                        //放一个i++一次，继续放下一个
                        i++;
                    }

                }else {
                    System.out.println("违法输入，重新输入");
                }
            } else if (i==6) {
                if (num >= 1 && num <= 16) {
                        //将号码放入彩民数组
                        caiMinArray[i] = num;
                        //放一个i++一次，继续放下一个
                        i++;
                }else {
                    System.out.println("违法输入，重新输入");
                }
            }
        }
    }

    //定义方法用于打印数组内号码
    public static void printArr(int[] arr) {
        for (int i = 0; i < 7; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    //定义方法计算红球个数
    public static int countRed(int[] arr, int[] caiMinArray) {
        //定义一个计数器
        int countRed = 0;
        //计算红球有几个一样的
        for (int i = 0; i < caiMinArray.length - 1; i++) {
            //把每一个彩民红球号码拿出来和奖池红球号码作比较
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j] == caiMinArray[i]) {
                    //有一个一样的加一下
                    countRed++;
                }
            }
        }
        System.out.println("红球有" + countRed + "个一样的");

        //返回红球一样的个数
        return countRed;
    }

    //定义方法计算蓝球个数
    public static int countBlue(int[] arr, int[] caiMinArray) {
        //定义蓝球计数器
        int countBlue = 0;
        //再看篮球是否一样
        if (arr[arr.length - 1] == caiMinArray[arr.length - 1]) {
            countBlue++;
        }
        System.out.println("蓝球有" + countBlue + "个一样的");
        return countBlue;
    }

    //看看中多少
    public static void getMoney(int countRed, int countBlue) {
        if (countBlue == 1) {
            if (countRed == 0 || countRed == 1 || countRed == 2) {
                System.out.println(5);
            } else if (countRed == 3) {
                System.out.println(10);
            } else if (countRed == 4) {
                System.out.println(200);
            } else if (countRed == 5) {
                System.out.println(3000);
            } else if (countRed == 6) {
                System.out.println(10000000);
            }
        } else if (countBlue == 0) {
            if (countRed == 4) {
                System.out.println(10);
            } else if (countRed == 5) {
                System.out.println(200);
            } else if (countRed == 6) {
                System.out.println(5000000);
            }else {
                System.out.println("没中");
            }
        }
    }
}
