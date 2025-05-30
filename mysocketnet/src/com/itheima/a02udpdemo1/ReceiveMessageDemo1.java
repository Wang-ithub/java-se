package com.itheima.a02udpdemo1;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class ReceiveMessageDemo1 {
    public static void main(String[] args) throws IOException {
        //接收数据
        //1.创建DatagramSocket对象（找快递公司,指定端口号(别人发哪个端口就要用哪个接收数据））
        DatagramSocket ds = new DatagramSocket(10086);

        //准备包来接收数据
        byte[] bytes = new byte[1024];
        DatagramPacket dp = new DatagramPacket(bytes, bytes.length);
        //接收数据，没有接收到数据就会一直在这边等待
        System.out.println("等待接收数据");
        ds.receive(dp);
        System.out.println("数据接收完毕");

        //解析数据包
        System.out.println("哪个地址发过来的:"+dp.getAddress());
        System.out.println("哪个端口发过来的:"+dp.getPort());
        byte[] data = dp.getData();
        String s = new String(data);
        System.out.println("接收到的数据:"+s);

        //释放资源（离开快递公司）
        ds.close();

    }
}
