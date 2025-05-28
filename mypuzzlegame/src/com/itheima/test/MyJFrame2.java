package com.itheima.test;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MyJFrame2 extends JFrame implements MouseListener {
    //创建按钮
    JButton jtb1=new JButton("点我啊");

    public MyJFrame2() {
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

        //给按钮绑定鼠标事件
        jtb1.addMouseListener(this);

        //把按钮添加到界面当中
        this.getContentPane().add(jtb1);



        //展示
        this.setVisible(true);
}

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("单击");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        System.out.println("按下不松");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        System.out.println("松开");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        System.out.println("划入");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        System.out.println("划出");
    }
}
