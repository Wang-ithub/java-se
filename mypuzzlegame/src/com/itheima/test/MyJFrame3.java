package com.itheima.test;

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MyJFrame3 extends JFrame implements KeyListener {

    public MyJFrame3() {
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


        //给整个界面添加键盘监听
        this.addKeyListener(this);


        //展示
        this.setVisible(true);
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("按下不松");
    }

    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println("松开按键");
        if (e.getKeyCode() == 65) {
            System.out.println("a");
        }else if (e.getKeyCode() == 66) {
            System.out.println("b");
        }
    }
}
