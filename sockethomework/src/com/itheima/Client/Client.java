package com.itheima.Client;

import java.io.IOException;
import java.net.Socket;

public class Client {
    public static void main(String[] args) throws IOException {
        //先连接服务器
        //创建Socket对象并指定服务器的IP地址和端口号
        Socket socket = new Socket("127.0.0.1", 8888);
        //来一个用户开一个线程,运行一个窗口就开一个线程
        new Thread(new MyRunable(socket)).start();
    }
}
