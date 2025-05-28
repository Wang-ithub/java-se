package com.itheima.test;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class MyJFrame extends JFrame implements ActionListener{

    //创建按钮
    JButton jtb1=new JButton("点我啊");
    JButton jtb2=new JButton("不要点我啊");

    public MyJFrame() {
        //创建对象时直接把界面大小设置好
        this.setSize(603,680);
        //设置标题
        this.setTitle("拼图小游戏_1.0");
        //设置界面永远在其他应用上面
        this.setAlwaysOnTop(true);
        //设置界面启动时出现在屏幕中间
        this.setLocationRelativeTo(null);
        //设置关闭一个界面程序就直接停止
        this.setDefaultCloseOperation(3);
        //取消默认的居中放置，只有取消了才会按照XY轴的形式添加组件
        this.setLayout(null);


       //创建按钮
        //设置位置和宽高
        jtb1.setBounds(0, 0, 100, 50);
        jtb2.setBounds(100, 0, 100, 50);
        //给按钮添加动作监听
        jtb1.addActionListener(this);
        jtb2.addActionListener(this);
        //把按钮添加到界面当中
        this.getContentPane().add(jtb1);
        this.getContentPane().add(jtb2);



        //展示
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        //判断点击的是哪个按钮
        if(e.getSource()==jtb1){
            jtb1.setSize(200,200);
        }else if(e.getSource()==jtb2){
            Random r=new Random();
            jtb2.setLocation(r.nextInt(500),r.nextInt(500));
        }
        System.out.println("按钮被点击");
    }
}
