package com.itheima.ui;

import javax.swing.*;

public class RegisterJFrame extends JFrame {
    public RegisterJFrame(){
        //设置宽高
        this.setSize(488,500);

        //设置标题
        this.setTitle("注册");
        //设置界面永远在其他应用上面
        this.setAlwaysOnTop(true);
        //设置界面启动时出现在屏幕中间
        this.setLocationRelativeTo(null);
        //设置关闭一个界面程序就直接停止
        this.setDefaultCloseOperation(3);

        //展示
        this.setVisible(true);
    }
}
