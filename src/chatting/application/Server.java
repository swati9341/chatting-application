package chatting.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Server extends JFrame implements ActionListener {

    JTextField text;
    JButton send;

    Server() {
        setSize(450, 700);
        setLocation(200, 50);
        setUndecorated(true);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        // HEADER PANEL
        JPanel p1 = new JPanel();
        p1.setBackground(new Color(7, 94, 84));
        p1.setBounds(0, 0, 450, 70);
        p1.setLayout(null);
        add(p1);

        // BACK ICON
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/3.png"));
        Image i2 = i1.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
        JLabel back = new JLabel(new ImageIcon(i2));
        back.setBounds(5, 20, 25, 25);
        p1.add(back);

        back.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent ae) {
                System.exit(0);
            }
        });

        // PROFILE ICON
        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons/1.png"));
        Image i5 = i4.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        JLabel profile = new JLabel(new ImageIcon(i5));
        profile.setBounds(40, 10, 50, 50);
        p1.add(profile);

        // VIDEO ICON
        ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("icons/video.png"));
        Image i8 = i7.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        JLabel video = new JLabel(new ImageIcon(i8));
        video.setBounds(290, 20, 30, 30);
        p1.add(video);

        // PHONE ICON
        ImageIcon i10 = new ImageIcon(ClassLoader.getSystemResource("icons/phone.png"));
        Image i11 = i10.getImage().getScaledInstance(35, 30, Image.SCALE_SMOOTH);
        JLabel phone = new JLabel(new ImageIcon(i11));
        phone.setBounds(340, 20, 35, 30);
        p1.add(phone);

        // MORE ICON
        ImageIcon i12 = new ImageIcon(ClassLoader.getSystemResource("icons/3icon.png"));
        Image i13 = i12.getImage().getScaledInstance(10, 25, Image.SCALE_SMOOTH);
        JLabel more = new JLabel(new ImageIcon(i13));
        more.setBounds(390, 20, 10, 25);
        p1.add(more);

        // NAME & STATUS
        JLabel name = new JLabel("Shivam");
        name.setBounds(110, 15, 100, 18);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("SAN_SERIF", Font.BOLD, 18));
        p1.add(name);

        JLabel status = new JLabel("Online");
        status.setBounds(110, 35, 100, 18);
        status.setForeground(Color.WHITE);
        status.setFont(new Font("SAN_SERIF", Font.PLAIN, 14));
        p1.add(status);

        // CHAT PANEL
        JPanel a1 = new JPanel();
        a1.setBounds(5, 75, 440, 570);
        a1.setBackground(Color.WHITE);
        add(a1);

        // TEXT FIELD
        text = new JTextField();
        text.setBounds(5, 655, 310, 40);
        text.setFont(new Font("SAN_SERIF", Font.PLAIN, 16));
        add(text);

        // SEND BUTTON — ADJUSTED
        send = new JButton("Send");
        send.setBounds(320, 655, 120, 40);
        send.setBackground(new Color(7, 94, 84));
        send.setForeground(Color.WHITE);
        send.setFont(new Font("SAN_SERIF", Font.BOLD, 16));
        send.setFocusPainted(false);
        send.addActionListener(this);
        add(send);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        System.out.println("Send button clicked: " + text.getText());
        text.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Server::new);
    }
}
