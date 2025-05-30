package com.itheima.a03udpdemo2;

import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class SendMessageDemo {
    public static void main(String[] args) throws IOException {
        //使用Udp发送数据

        //创建datagramSocket对象,随机一个端口进行发送
        DatagramSocket ds = new DatagramSocket();

        //打包数据
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入要发送的数据");
            //发送什么数据
            String str = sc.nextLine();
            if("886".equals(str)){
                break;
            }
            byte[] bytes = str.getBytes();
            //发送到哪里
            InetAddress ip = InetAddress.getByName("127.0.0.1");
            //发送的端口号
            int port = 10086;
            DatagramPacket dp = new DatagramPacket(bytes, bytes.length, ip, port);

            //发送
            ds.send(dp);
        }

        //释放资源
        ds.close();
    }
}
