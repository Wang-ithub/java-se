package com.itheima.test;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Test2 {
    public static void main(String[] args) {
        //创建一个窗体
        JFrame jFrame = new JFrame();
        //设置界面宽高
        jFrame.setSize(603, 680);
        //设置界面标题
        jFrame.setTitle("事件演示");
        //设置界面永远在其他应用上面
        jFrame.setAlwaysOnTop(true);
        //设置界面启动时出现在屏幕中间
        jFrame.setLocationRelativeTo(null);
        //设置关闭一个界面程序就直接停止
        jFrame.setDefaultCloseOperation(3);
        //取消默认的居中放置，只有取消了才会按照XY轴的形式添加组件
        jFrame.setLayout(null);

        //添加组件
        //创建按钮
        JButton jtb=new JButton("点我啊");
        //设置位置和宽高
        jtb.setBounds(0, 0, 100, 50);
        //给按钮添加动作监听
        jtb.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("按钮1被点击");
            }
        });
        //把按钮添加到界面当中
        jFrame.getContentPane().add(jtb);




        //展示
        jFrame.setVisible(true);
    }
}
