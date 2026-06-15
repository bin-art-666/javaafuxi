package FrameTest;
import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class test {
    public static void main(String[] args) {
        System.out.println("你好");

        JFrame frame = new JFrame("这是一个测试");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(10,10,400,300);

        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("文件");
        JMenu helpMenu = new JMenu("帮助");

        JMenuItem openItem = new JMenuItem("打开");
        JMenuItem closeItem = new JMenuItem("关闭");
        JMenuItem exitItem = new JMenuItem("退出");

        JMenuItem openHelp = new JMenuItem("查看");
        fileMenu.add(openItem);
        fileMenu.add(closeItem);

        helpMenu.add(openHelp);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        frame.setJMenuBar(menuBar);

        frame.setJMenuBar(menuBar);

        JTextArea textArea = new JTextArea();
        textArea.setEditable(true);
        textArea.setText("不告诉你");

        // 为菜单项添加功能
        openItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("点击了“打开”");
            }
        });


        exitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);  // 退出程序
            }
        });


        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        frame.setResizable(true);
        frame.setVisible(true);
    }
}
