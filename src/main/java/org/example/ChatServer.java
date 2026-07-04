package org.example;

import java.io.*;
import java.net.*;
import java.util.*;
import javax.swing.*;

public class ChatServer {
    private static final int PORT = 8888;
    private static Set<ClientHandler> clients = new HashSet<>();
    private static JTextArea logArea;

    public static void main(String[] args) {
        // 简单日志窗口
        JFrame frame = new JFrame("聊天服务器");
        logArea = new JTextArea();
        logArea.setEditable(false);
        frame.add(new JScrollPane(logArea));
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            log("服务器启动，端口: " + PORT);
            while (true) {
                Socket socket = serverSocket.accept();
                log("新客户端连接: " + socket.getInetAddress());
                ClientHandler handler = new ClientHandler(socket);
                clients.add(handler);
                new Thread(handler).start();
            }
        } catch (IOException e) {
            log("服务器错误: " + e.getMessage());
        }
    }

    public static void log(String msg) {
        SwingUtilities.invokeLater(() -> logArea.append(msg + "\n"));
    }

    public static void broadcast(String msg, ClientHandler exclude) {
        for (ClientHandler client : clients) {
            if (client != exclude) {
                client.send(msg);
            }
        }
    }

    public static void removeClient(ClientHandler client) {
        clients.remove(client);
    }

    private static class ClientHandler implements Runnable {
        private Socket socket;
        private PrintWriter out;
        private BufferedReader in;
        private String name;

        public ClientHandler(Socket socket) {
            this.socket = socket;
            try {
                out = new PrintWriter(socket.getOutputStream(), true);
                in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        public void send(String msg) {
            out.println(msg);
        }

        @Override
        public void run() {
            try {
                out.println("请输入昵称:");
                name = in.readLine();
                if (name == null || name.trim().isEmpty()) name = "匿名";
                broadcast("【系统】" + name + " 加入了聊天室", this);
                out.println("【系统】欢迎 " + name + "，当前在线人数: " + clients.size());

                String msg;
                while ((msg = in.readLine()) != null) {
                    if (msg.equalsIgnoreCase("exit")) break;
                    broadcast("[" + name + "]: " + msg, this);
                }
            } catch (IOException e) {
                log(name + " 断开连接");
            } finally {
                removeClient(this);
                broadcast("【系统】" + name + " 离开了聊天室", this);
                try { socket.close(); } catch (IOException e) {}
            }
        }
    }
}
