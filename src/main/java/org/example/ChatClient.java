package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class ChatClient extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendBtn;
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private String name;

    public ChatClient(String serverIp, int port) {
        setTitle("聊天室");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 上方聊天显示区
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        JScrollPane scroll = new JScrollPane(chatArea);
        add(scroll, BorderLayout.CENTER);

        // 下方输入区
        JPanel bottom = new JPanel(new BorderLayout());
        inputField = new JTextField();
        sendBtn = new JButton("发送");
        bottom.add(inputField, BorderLayout.CENTER);
        bottom.add(sendBtn, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);

        // 弹窗输入昵称
        name = JOptionPane.showInputDialog(this, "请输入聊天昵称:");
        if (name == null || name.trim().isEmpty()) name = "匿名";

        // 连接服务器
        try {
            socket = new Socket(serverIp, port);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // 先发送昵称
            out.println(name);

            // 接收线程
            new Thread(() -> {
                String msg;
                try {
                    while ((msg = in.readLine()) != null) {
                        final String finalMsg = msg;
                        SwingUtilities.invokeLater(() -> chatArea.append(finalMsg + "\n"));
                    }
                } catch (IOException e) {
                    SwingUtilities.invokeLater(() -> chatArea.append("【系统】连接已断开\n"));
                }
            }).start();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "连接服务器失败: " + e.getMessage());
            dispose();
            return;
        }

        // 发送事件
        ActionListener sendAction = e -> send();
        sendBtn.addActionListener(sendAction);
        inputField.addActionListener(sendAction);

        setVisible(true);
    }

    private void send() {
        String text = inputField.getText().trim();
        if (!text.isEmpty()) {
            out.println(text);
            chatArea.append("[我]: " + text + "\n");
            inputField.setText("");
        }
    }

    @Override
    public void dispose() {
        try {
            if (out != null) out.println("exit");
            if (socket != null) socket.close();
        } catch (IOException e) {}
        super.dispose();
    }
}