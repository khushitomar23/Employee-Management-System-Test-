package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class login extends JFrame implements ActionListener {
    JTextField tuser;
    JPasswordField tpass;
    JButton login, back;

    login() {
        JLabel username = new JLabel("Username");
        username.setBounds(40, 20, 100, 30);
        add(username);
        tuser = new JTextField();
        tuser.setBounds(150, 20, 150, 30);
        add(tuser);

        JLabel password = new JLabel("Password");
        password.setBounds(40, 70, 100, 30);
        add(password);
        tpass = new JPasswordField();
        tpass.setBounds(150, 70, 150, 30);
        add(tpass);

        login = new JButton("LOGIN");
        login.setBounds(150, 140, 150, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.white);
        login.addActionListener(this);
        add(login);

        back = new JButton("BACK");
        back.setBounds(150, 180, 150, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/second.png"));
        Image i22 = i11.getImage().getScaledInstance(300, 200, Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22);
        JLabel imgg = new JLabel(i33);
        imgg.setBounds(300, 20, 300, 200);
        add(imgg);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/LoginB.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0, 0, 600, 300);
        add(img);

        setSize(600, 300);
        setLocation(450, 200);
        setLayout(null);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == login) {
            try {
                String username = tuser.getText();
                String password = tpass.getText();
                conn conn = new conn();
                String query = "select * from login where username = '" + username + "'and password = '" + password + "'";
                ResultSet resultSet = conn.statement.executeQuery(query);
                if (resultSet.next()) {
                    setVisible(false);
                    new main_class();

                } else {
                    JOptionPane.showMessageDialog(null, "invalid username or password");
                }
            } catch (Exception c) {
                c.printStackTrace();
            }
        } else if (e.getSource() == back) {
            System.exit(23);
        }
    }

    public static void main(String[] args) {
        new login();

    }
}