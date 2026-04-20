package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Cancel extends JFrame implements ActionListener{
    
    JTextField tfpnr;
    JLabel tfname, cancellationno, lblfcode, lbldateoftravel, lblRoute, lblPrice;
    JButton fetchButton, cancelBtn;
    String currentPNR = "";
    
    public Cancel() {
        setTitle("Cancel Ticket");
        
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
                g2.setColor(UIStyle.DANGER);
                g2.fillRoundRect(0, 0, getWidth(), 5, 25, 25);
                g2.setColor(UIStyle.BORDER);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 25, 25);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setLayout(null);
        card.setPreferredSize(new Dimension(750, 480));
        
        // Header
        JLabel icon = new JLabel("❌", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        icon.setBounds(0, 15, 750, 38);
        card.add(icon);
        
        JLabel heading = new JLabel("Ticket Cancellation", SwingConstants.CENTER);
        heading.setFont(UIStyle.FONT_HEADING);
        heading.setForeground(UIStyle.DANGER);
        heading.setBounds(0, 50, 750, 35);
        card.add(heading);
        
        JLabel warning = new JLabel("Warning: Cancellation is permanent and cannot be undone.", SwingConstants.CENTER);
        warning.setFont(UIStyle.FONT_SMALL);
        warning.setForeground(UIStyle.DANGER);
        warning.setBounds(0, 82, 750, 18);
        card.add(warning);
        
        int leftX = 60, fieldX = 230, y = 115, gap = 45, fieldW = 200, fieldH = 35;
        
        card.add(posLabel("PNR Number", leftX, y));
        tfpnr = UIStyle.createStyledTextField(15);
        tfpnr.setBounds(fieldX, y, fieldW, fieldH);
        card.add(tfpnr);
        fetchButton = UIStyle.createPrimaryButton("🔍  Look Up");
        fetchButton.setBounds(fieldX + fieldW + 10, y, 140, fieldH);
        fetchButton.addActionListener(this);
        card.add(fetchButton);
        
        y += gap + 8;
        card.add(posLabel("Passenger Name", leftX, y));
        tfname = UIStyle.createValueLabel();
        tfname.setBounds(fieldX, y, 300, 25);
        card.add(tfname);
        
        y += gap;
        card.add(posLabel("Flight Code", leftX, y));
        lblfcode = UIStyle.createValueLabel();
        lblfcode.setBounds(fieldX, y, 200, 25);
        card.add(lblfcode);
        
        y += gap;
        card.add(posLabel("Route", leftX, y));
        lblRoute = UIStyle.createValueLabel();
        lblRoute.setBounds(fieldX, y, 300, 25);
        card.add(lblRoute);
        
        y += gap;
        card.add(posLabel("Travel Date", leftX, y));
        lbldateoftravel = UIStyle.createValueLabel();
        lbldateoftravel.setBounds(fieldX, y, 200, 25);
        card.add(lbldateoftravel);
        
        y += gap;
        card.add(posLabel("Refund Amount", leftX, y));
        lblPrice = UIStyle.createValueLabel();
        lblPrice.setForeground(UIStyle.SUCCESS);
        lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblPrice.setBounds(fieldX, y, 200, 28);
        card.add(lblPrice);
        
        // Cancel image
        try {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/cancel.jpg"));
            Image i2 = i1.getImage().getScaledInstance(140, 140, Image.SCALE_SMOOTH);
            JLabel lblimage = new JLabel(new ImageIcon(i2));
            lblimage.setBounds(565, 130, 150, 150);
            card.add(lblimage);
        } catch (Exception e) {}
        
        // Cancel button
        cancelBtn = UIStyle.createDangerButton("✕  CANCEL THIS TICKET");
        cancelBtn.setBounds(220, 425, 310, 42);
        cancelBtn.addActionListener(this);
        cancelBtn.setEnabled(false); // Disabled until ticket is fetched
        card.add(cancelBtn);
        
        mainPanel.add(card);
        setSize(850, 580);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private JLabel posLabel(String text, int x, int y) {
        JLabel lbl = UIStyle.createLabel(text);
        lbl.setBounds(x, y, 160, 25);
        return lbl;
    }
    
    public void actionPerformed(ActionEvent ae) {
        DatabaseManager db = DatabaseManager.getInstance();
        
        if (ae.getSource() == fetchButton) {
            String pnr = tfpnr.getText().trim();
            if (pnr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a PNR number.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            HashMap<String, String> res = db.getReservationByPNR(pnr);
            if (res != null) {
                currentPNR = pnr;
                tfname.setText(res.get("name")); 
                lblfcode.setText(res.get("flightname") + " (" + res.get("flightcode") + ")"); 
                lblRoute.setText(res.get("src") + " → " + res.get("des"));
                lbldateoftravel.setText(res.get("ddate"));
                lblPrice.setText("₹ " + res.get("price"));
                cancelBtn.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No active booking found with PNR: " + pnr + "\n\nPlease check the PNR number and try again.", 
                    "Booking Not Found", JOptionPane.WARNING_MESSAGE);
                cancelBtn.setEnabled(false);
            }
        } else if (ae.getSource() == cancelBtn) {
            // Confirmation dialog
            int confirm = JOptionPane.showConfirmDialog(this,
                "⚠ ARE YOU SURE?\n\n" +
                "Passenger: " + tfname.getText() + "\n" +
                "Flight: " + lblfcode.getText() + "\n" +
                "Route: " + lblRoute.getText() + "\n" +
                "Date: " + lbldateoftravel.getText() + "\n" +
                "Refund: " + lblPrice.getText() + "\n\n" +
                "This action cannot be undone!",
                "Confirm Cancellation", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                String cancelNo = db.cancelReservation(currentPNR);
                if (cancelNo != null) {
                    JOptionPane.showMessageDialog(this,
                        "TICKET CANCELLED\n\n" +
                        "Cancellation No: " + cancelNo + "\n" +
                        "PNR: " + currentPNR + "\n" +
                        "Refund of " + lblPrice.getText() + " will be processed.\n\n" +
                        "Please save your Cancellation Number for reference.",
                        "Cancellation Confirmed", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                }
            }
        } 
    }

    public static void main(String[] args) {
        new Cancel();
    }
}
