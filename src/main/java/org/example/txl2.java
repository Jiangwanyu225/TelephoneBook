package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

public class txl2 extends JFrame {

	private JPanel contentPane;
	private JTable table;
	JbdcObdcConnection con = new JbdcObdcConnection();
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;

	public static void main(String[] args) {
		// 后台启动聊天服务器
		new Thread(() -> {
			try {
				ChatServer.main(args);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}).start();

		// 启动通讯录主界面
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					txl2 frame = new txl2();
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public txl2() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 360);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JButton btnNewButton = new JButton("\u67E5\u8BE2\u5168\u90E8");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DefaultTableModel tm = (DefaultTableModel) table.getModel();
				tm.setRowCount(0);
				String s = "SELECT * FROM t_contact";
				ResultSet rs = con.executeQuery(s);
				if (rs == null) {
					JOptionPane.showMessageDialog(null, "查询失败，请检查数据库表名/字段名");
					return;
				}
				try {
					while (rs.next()) {
						Vector v = new Vector();
						for (int i = 1; i <= 3; i++) {
							v.add(rs.getString(i));
						}
						tm.addRow(v);
					}
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
		});
		btnNewButton.setBounds(288, 119, 93, 23);
		contentPane.add(btnNewButton);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(81, 152, 300, 100);
		contentPane.add(scrollPane);

		table = new JTable();
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				info frame = new info();
				frame.setVisible(true);
				int n = table.getSelectedRow();
				String sid = table.getValueAt(n, 0).toString();
				String sname = table.getValueAt(n, 1).toString();
				String sphone = table.getValueAt(n, 2).toString();
				textField_3.setText(sname);
				textField_4.setText(sphone);
				frame.textField.setText(sid);
				frame.textField_1.setText(sname);
				frame.textField_2.setText(sphone);
				frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
				frame.setLocationRelativeTo(null);
			}
		});
		table.setSelectionBackground(Color.YELLOW);
		table.setSelectionForeground(Color.RED);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		scrollPane.setViewportView(table);
		table.setModel(new DefaultTableModel(
				new Object[][] {
						{null, null, null},
				},
				new String[] {
						"id", "name", "phone"
				}
		));

		textField = new JTextField();
		textField.setBounds(206, 25, 66, 21);
		contentPane.add(textField);
		textField.setColumns(10);

		JButton btnNewButton_1 = new JButton("\u5220\u9664");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String sname = textField.getText().toString();
				String s = "DELETE FROM t_contact WHERE name='" + sname + "'";
				con.executeUpdate(s);
			}
		});
		btnNewButton_1.setBounds(288, 24, 93, 23);
		contentPane.add(btnNewButton_1);

		JLabel lblName = new JLabel("Name:");
		lblName.setBounds(165, 28, 44, 15);
		contentPane.add(lblName);

		JLabel lblTel = new JLabel("Tel:");
		lblTel.setBounds(165, 59, 44, 15);
		contentPane.add(lblTel);

		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(206, 56, 66, 21);
		contentPane.add(textField_1);

		JLabel label_1 = new JLabel("Name:");
		label_1.setBounds(48, 62, 44, 15);
		contentPane.add(label_1);

		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(89, 59, 66, 21);
		contentPane.add(textField_2);

		JButton button = new JButton("\u65B0\u589E");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String sphone = textField_1.getText();
				String sname = textField_2.getText();
				String s = "INSERT INTO t_contact(name,phone) VALUES('" + sname + "','" + sphone + "')";
				con.executeUpdate(s);
			}
		});
		button.setBounds(288, 57, 93, 23);
		contentPane.add(button);

		JLabel label = new JLabel("Name:");
		label.setBounds(48, 90, 44, 15);
		contentPane.add(label);

		textField_3 = new JTextField();
		textField_3.setEditable(false);
		textField_3.setColumns(10);
		textField_3.setBounds(89, 87, 66, 21);
		contentPane.add(textField_3);

		JLabel label_2 = new JLabel("Tel:");
		label_2.setBounds(165, 87, 44, 15);
		contentPane.add(label_2);

		textField_4 = new JTextField();
		textField_4.setColumns(10);
		textField_4.setBounds(206, 84, 66, 21);
		contentPane.add(textField_4);

		JButton button_1 = new JButton("\u66F4\u65B0");
		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String sname = textField_3.getText().toString();
				String sphone = textField_4.getText().toString();
				String s = "UPDATE t_contact SET phone='" + sphone + "' WHERE name='" + sname + "'";
				con.executeUpdate(s);
			}
		});
		button_1.setBounds(288, 85, 93, 23);
		contentPane.add(button_1);

		JButton btnChat = new JButton("\u804A\u5929");
		btnChat.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new ChatClient("127.0.0.1", 8888);
			}
		});
		btnChat.setBounds(288, 265, 93, 23);
		contentPane.add(btnChat);
	}
}
