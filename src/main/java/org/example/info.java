package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class info extends JFrame {

	private JPanel contentPane;
	JTextField textField;
	JTextField textField_1;
	JTextField textField_2;
	JbdcObdcConnection con = new JbdcObdcConnection();
	String table="t_contact";

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					info frame = new info();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public info() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 343, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("ID:");
		lblNewLabel.setBounds(74, 48, 54, 15);
		contentPane.add(lblNewLabel);

		textField = new JTextField();
		textField.setEditable(false);
		textField.setBounds(121, 45, 142, 21);
		contentPane.add(textField);
		textField.setColumns(10);

		JLabel lblNewLabel_1 = new JLabel("Name:");
		lblNewLabel_1.setBounds(74, 95, 54, 15);
		contentPane.add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Tel:");
		lblNewLabel_2.setBounds(74, 133, 54, 15);
		contentPane.add(lblNewLabel_2);

		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(121, 92, 142, 21);
		contentPane.add(textField_1);

		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(121, 130, 142, 21);
		contentPane.add(textField_2);

		JButton btnNewButton = new JButton("\u4FEE\u6539");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String id = textField.getText().toString();
				String name = textField_1.getText().toString();
				String up_phone = textField_2.getText().toString();

				String s = "UPDATE " + table + " SET phone = '" + up_phone + "', name = '" + name + "' WHERE id = '"
						+ id + "'";
				if (con.executeUpdate(s)) {
					JOptionPane.showMessageDialog(null, "更新成功");
					info.this.dispose();
				} else
					JOptionPane.showMessageDialog(null, "更新失败");
			}
		});
		btnNewButton.setBounds(51, 191, 93, 23);
		contentPane.add(btnNewButton);

		JButton btnNewButton_1 = new JButton("\u5220\u9664");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String id = textField.getText().toString();
				String s = "DELETE FROM " + table + " WHERE  id = '" + id + "' ";
				if (con.executeUpdate(s)) {
					JOptionPane.showMessageDialog(null, "删除成功");
					info.this.dispose();
				} else
					JOptionPane.showMessageDialog(null, "删除失败");
			}
		});
		btnNewButton_1.setBounds(174, 191, 93, 23);
		contentPane.add(btnNewButton_1);
	}
}
