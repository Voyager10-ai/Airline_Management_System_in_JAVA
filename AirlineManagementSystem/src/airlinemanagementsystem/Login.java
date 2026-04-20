package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class Login extends JFrame implements ActionListener{
    JButton submit, reset, close;
    JTextField tfusername;
    JPasswordField tfpassword;
    
    public Login() {
        UIStyle.applyGlobalStyle();
        
        setTitle("Airline Management System - Login");
        setUndecorated(false);
        
        // Gradient background panel
        JPanel mainPanel = UIStyle.createGradientPanel();
        mainPanel.setLayout(new GridBagLayout());
        setContentPane(mainPanel);
        
        // Card panel
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(UIStyle.BG_CARD);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                // Subtle border glow
                g2.setColor(UIStyle.BORDER);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 25, 25);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setLayout(null);
        card.setPreferredSize(new Dimension(420, 380));
        
        // Airline icon / title area
        JLabel icon = new JLabel("✈", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        icon.setForeground(UIStyle.ACCENT);
        icon.setBounds(0, 20, 420, 55);
        card.add(icon);
        
        JLabel title = new JLabel("Airline Management", SwingConstants.CENTER);
        title.setFont(UIStyle.FONT_HEADING);
        title.setForeground(UIStyle.GOLD);
        title.setBounds(0, 75, 420, 35);
        card.add(title);
        
        JLabel subtitle = new JLabel("Sign in to continue", SwingConstants.CENTER);
        subtitle.setFont(UIStyle.FONT_SMALL);
        subtitle.setForeground(UIStyle.TEXT_SECONDARY);
        subtitle.setBounds(0, 110, 420, 20);
        card.add(subtitle);
        
        // Username
        JLabel lblusername = UIStyle.createLabel("Username");
        lblusername.setBounds(50, 150, 320, 20);
        card.add(lblusername);
        
        tfusername = UIStyle.createStyledTextField(20);
        tfusername.setBounds(50, 172, 320, 38);
        card.add(tfusername);
        
        // Password
        JLabel lblpassword = UIStyle.createLabel("Password");
        lblpassword.setBounds(50, 218, 320, 20);
        card.add(lblpassword);
        
        tfpassword = UIStyle.createStyledPasswordField(20);
        tfpassword.setBounds(50, 240, 320, 38);
        card.add(tfpassword);
        
        // Buttons
        submit = UIStyle.createPrimaryButton("Sign In");
        submit.setBounds(50, 300, 150, 40);
        submit.addActionListener(this);
        card.add(submit);
        
        reset = UIStyle.createSecondaryButton("Reset");
        reset.setBounds(220, 300, 70, 40);
        reset.addActionListener(this);
        card.add(reset);
        
        close = UIStyle.createDangerButton("Exit");
        close.setBounds(300, 300, 70, 40);
        close.addActionListener(this);
        card.add(close);
        
        mainPanel.add(card);
        
        setSize(550, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String username = tfusername.getText();
            String password = new String(tfpassword.getPassword());
            
            DatabaseManager db = DatabaseManager.getInstance();
            if (db.validateLogin(username, password)) {
                new Home();
                setVisible(false);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Username or Password");
            }
        } else if (ae.getSource() == close) {
            System.exit(0);
        } else if (ae.getSource() == reset) {
            tfusername.setText("");
            tfpassword.setText("");
        }
    }
    
    public static void main(String[] args) {
        new Login();
    }
}
