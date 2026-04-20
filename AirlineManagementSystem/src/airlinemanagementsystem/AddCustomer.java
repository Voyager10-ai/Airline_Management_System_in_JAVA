package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddCustomer extends JFrame implements ActionListener{
    
    JTextField tfname, tfphone, tfaadhar, tfnationality, tfaddress;
    JRadioButton rbmale, rbfemale;
    
    public AddCustomer() {
        setTitle("Add Customer Details");
        
        JPanel mainPanel = UIStyle.createGradientPanel();
        mainPanel.setLayout(new GridBagLayout());
        setContentPane(mainPanel);
        
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(UIStyle.BG_CARD);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                g2.setColor(UIStyle.BORDER);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 25, 25);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setLayout(null);
        card.setPreferredSize(new Dimension(700, 540));
        
        // Header
        JLabel icon = new JLabel("👤", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        icon.setBounds(0, 15, 700, 40);
        card.add(icon);
        
        JLabel heading = UIStyle.createHeading("Add Customer Details");
        heading.setBounds(0, 55, 700, 35);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(heading);
        
        int leftX = 50, fieldX = 220, y = 115, gap = 55, fieldW = 220, fieldH = 35;
        
        card.add(positionLabel(UIStyle.createLabel("Full Name *"), leftX, y));
        tfname = UIStyle.createStyledTextField(20);
        tfname.setBounds(fieldX, y, fieldW, fieldH);
        card.add(tfname);
        
        y += gap;
        card.add(positionLabel(UIStyle.createLabel("Nationality *"), leftX, y));
        tfnationality = UIStyle.createStyledTextField(20);
        tfnationality.setText("Indian");
        tfnationality.setBounds(fieldX, y, fieldW, fieldH);
        card.add(tfnationality);
        
        y += gap;
        card.add(positionLabel(UIStyle.createLabel("Aadhar Number *"), leftX, y));
        tfaadhar = UIStyle.createStyledTextField(20);
        tfaadhar.setBounds(fieldX, y, fieldW, fieldH);
        card.add(tfaadhar);
        
        // Aadhar hint
        JLabel hintAadhar = new JLabel("12-digit number");
        hintAadhar.setFont(UIStyle.FONT_SMALL);
        hintAadhar.setForeground(UIStyle.TEXT_SECONDARY);
        hintAadhar.setBounds(fieldX, y + fieldH + 2, fieldW, 15);
        card.add(hintAadhar);
        
        y += gap + 10;
        card.add(positionLabel(UIStyle.createLabel("Address *"), leftX, y));
        tfaddress = UIStyle.createStyledTextField(20);
        tfaddress.setBounds(fieldX, y, fieldW, fieldH);
        card.add(tfaddress);
        
        y += gap;
        card.add(positionLabel(UIStyle.createLabel("Gender *"), leftX, y));
        ButtonGroup gendergroup = new ButtonGroup();
        rbmale = UIStyle.createRadioButton("Male");
        rbmale.setBounds(fieldX, y, 90, 30);
        rbmale.setSelected(true);
        card.add(rbmale);
        rbfemale = UIStyle.createRadioButton("Female");
        rbfemale.setBounds(fieldX + 100, y, 90, 30);
        card.add(rbfemale);
        gendergroup.add(rbmale);
        gendergroup.add(rbfemale);
        
        y += gap;
        card.add(positionLabel(UIStyle.createLabel("Phone Number *"), leftX, y));
        tfphone = UIStyle.createStyledTextField(20);
        tfphone.setBounds(fieldX, y, fieldW, fieldH);
        card.add(tfphone);
        
        // Hint
        JLabel hintPhone = new JLabel("10-digit mobile number");
        hintPhone.setFont(UIStyle.FONT_SMALL);
        hintPhone.setForeground(UIStyle.TEXT_SECONDARY);
        hintPhone.setBounds(fieldX, y + fieldH + 2, fieldW, 15);
        card.add(hintPhone);
        
        // Image on right
        try {
            ImageIcon image = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/emp.png"));
            Image scaled = image.getImage().getScaledInstance(130, 180, Image.SCALE_SMOOTH);
            JLabel lblimage = new JLabel(new ImageIcon(scaled));
            lblimage.setBounds(510, 130, 150, 200);
            card.add(lblimage);
        } catch (Exception e) {}
        
        // Buttons
        JButton save = UIStyle.createGoldButton("✓  SAVE CUSTOMER");
        save.setBounds(140, 485, 200, 42);
        save.addActionListener(this);
        card.add(save);
        
        JButton clear = UIStyle.createSecondaryButton("Clear");
        clear.setBounds(360, 485, 120, 42);
        clear.addActionListener(e -> clearFields());
        card.add(clear);
        
        JButton close = UIStyle.createDangerButton("Close");
        close.setBounds(500, 485, 100, 42);
        close.addActionListener(e -> dispose());
        card.add(close);
        
        mainPanel.add(card);
        setSize(800, 640);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private JLabel positionLabel(JLabel lbl, int x, int y) {
        lbl.setBounds(x, y, 160, 25);
        return lbl;
    }
    
    private void clearFields() {
        tfname.setText("");
        tfnationality.setText("Indian");
        tfaadhar.setText("");
        tfaddress.setText("");
        tfphone.setText("");
        rbmale.setSelected(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        String name = tfname.getText().trim();
        String nationality = tfnationality.getText().trim();
        String phone = tfphone.getText().trim();
        String address = tfaddress.getText().trim();
        String aadhar = tfaadhar.getText().trim();
        String gender = rbmale.isSelected() ? "Male" : "Female";
        
        // === VALIDATION ===
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the customer's name.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            tfname.requestFocus();
            return;
        }
        if (nationality.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter nationality.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            tfnationality.requestFocus();
            return;
        }
        if (aadhar.isEmpty() || aadhar.length() != 12 || !aadhar.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid 12-digit Aadhar number.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            tfaadhar.requestFocus();
            return;
        }
        if (address.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an address.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            tfaddress.requestFocus();
            return;
        }
        if (phone.isEmpty() || phone.length() != 10 || !phone.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid 10-digit phone number.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            tfphone.requestFocus();
            return;
        }
        
        // Check if Aadhar already registered
        DatabaseManager db = DatabaseManager.getInstance();
        if (db.isAadharRegistered(aadhar)) {
            JOptionPane.showMessageDialog(this, "A customer with this Aadhar number is already registered!", "Duplicate Entry", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        db.addPassenger(name, nationality, phone, address, aadhar, gender);
        
        JOptionPane.showMessageDialog(this, 
            "Customer Added Successfully!\n\n" +
            "Name: " + name + "\n" +
            "Aadhar: " + aadhar + "\n" +
            "Phone: " + phone + "\n\n" +
            "The customer can now book flights using their Aadhar number.",
            "Success", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }

    public static void main(String[] args) {
        new AddCustomer();
    }
}
