package chatting.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class Client extends JFrame implements ActionListener {

    JTextField text;
    JPanel chatArea;
    JButton send;
    static Socket s;
    static DataInputStream din;
    static DataOutputStream dout;

    Client() {
        setSize(450, 700);
        setLocation(700, 50);
        setUndecorated(true);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JPanel p1 = new JPanel();
        p1.setBackground(new Color(7, 94, 84));
        p1.setBounds(0, 0, 450, 70);
        p1.setLayout(null);
        add(p1);

        JLabel back = new JLabel(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/3.png"))
                .getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH)));
        back.setBounds(5, 20, 25, 25);
        p1.add(back);
        back.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent ae) {
                System.exit(0);
            }
        });

        JLabel profile = new JLabel(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/2.png"))
                .getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH)));
        profile.setBounds(40, 10, 50, 50);
        p1.add(profile);

        JLabel name = new JLabel("Server");
        name.setBounds(110, 15, 100, 18);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("SAN_SERIF", Font.BOLD, 18));
        p1.add(name);

        JLabel status = new JLabel("Online");
        status.setBounds(110, 35, 100, 18);
        status.setForeground(Color.WHITE);
        status.setFont(new Font("SAN_SERIF", Font.PLAIN, 14));
        p1.add(status);

        chatArea = new JPanel();
        chatArea.setBounds(5, 75, 440, 570);
        chatArea.setLayout(new BoxLayout(chatArea, BoxLayout.Y_AXIS));
        add(chatArea);

        text = new JTextField();
        text.setBounds(5, 655, 310, 40);
        text.setFont(new Font("SAN_SERIF", Font.PLAIN, 16));
        add(text);

        send = new JButton("Send");
        send.setBounds(320, 655, 120, 40);
        send.setBackground(new Color(7, 94, 84));
        send.setForeground(Color.WHITE);
        send.setFont(new Font("SAN_SERIF", Font.BOLD, 16));
        send.setFocusPainted(false);
        send.addActionListener(this);
        add(send);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            String out = text.getText();
            if (!out.isEmpty()) {
                JPanel p2 = formatLabel(out);
                JPanel right = new JPanel(new BorderLayout());
                right.add(p2, BorderLayout.LINE_END);
                chatArea.add(right);

                dout.writeUTF(out);
                text.setText("");
                validate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static JPanel formatLabel(String out) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JLabel output = new JLabel("<html><p style=\"width:150px\">" + out + "</p></html>");
        output.setFont(new Font("Tahoma", Font.PLAIN, 16));
        output.setBackground(new Color(220, 248, 198));
        output.setOpaque(true);
        output.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 50));
        panel.add(output);
        return panel;
    }

    public static void main(String[] args) {
        new Client().setVisible(true);

        try {
            s = new Socket("127.0.0.1", 6001);
            din = new DataInputStream(s.getInputStream());
            dout = new DataOutputStream(s.getOutputStream());

            while (true) {
                String msgInput = din.readUTF();
                JPanel panel = formatLabel(msgInput);

                JPanel left = new JPanel(new BorderLayout());
                left.add(panel, BorderLayout.LINE_START);

                SwingUtilities.invokeLater(() -> {
                    Client frame = (Client) JFrame.getFrames()[0];
                    frame.chatArea.add(left);
                    frame.validate();
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
