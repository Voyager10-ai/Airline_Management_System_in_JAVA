package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class BoardingPass extends JFrame implements ActionListener{
    
    JTextField tfpnr;
    JLabel tfname, tfnationality, lblsrc, lbldest, labelfname, labelfcode, labeldate, labelPrice, labelStatus;
    JButton fetchButton;
    JPanel passCard;
    
    public BoardingPass() {
        setTitle("Boarding Pass");
        
        JPanel mainPanel = UIStyle.createGradientPanel();
        mainPanel.setLayout(new GridBagLayout());
        setContentPane(mainPanel);
        
        // Outer container
        JPanel container = new JPanel();
        container.setOpaque(false);
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        
        // Search panel
        JPanel searchPanel = new JPanel();
        searchPanel.setOpaque(false);
        searchPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        
        JLabel lbl = UIStyle.createLabel("Enter PNR Number:");
        searchPanel.add(lbl);
        
        tfpnr = UIStyle.createStyledTextField(15);
        tfpnr.setPreferredSize(new Dimension(200, 38));
        searchPanel.add(tfpnr);
        
        fetchButton = UIStyle.createGoldButton("🎟  Get Boarding Pass");
        fetchButton.setPreferredSize(new Dimension(220, 40));
        fetchButton.addActionListener(this);
        searchPanel.add(fetchButton);
        
        container.add(searchPanel);
        container.add(Box.createVerticalStrut(10));
        
        // Boarding pass card
        passCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Main card
                g2.setColor(UIStyle.BG_CARD);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                // Gold top strip
                g2.setColor(UIStyle.GOLD);
                g2.fillRect(0, 0, getWidth(), 50);
                g2.fillRoundRect(0, 0, getWidth(), 55, 25, 25);
                // Border
                g2.setColor(UIStyle.BORDER);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 25, 25);
                // Dashed tear line
                g2.setColor(new Color(255, 255, 255, 60));
                g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{10, 5}, 0));
                g2.drawLine(680, 55, 680, getHeight()-10);
                g2.dispose();
            }
        };
        passCard.setOpaque(false);
        passCard.setPreferredSize(new Dimension(950, 380));
        passCard.setMaximumSize(new Dimension(950, 380));
        passCard.setLayout(null);
        passCard.setVisible(false); // Hidden until PNR is entered
        
        // === TOP GOLD BAR ===
        JLabel airline = new JLabel("✈  AIR INDIA", SwingConstants.LEFT);
        airline.setFont(new Font("Segoe UI", Font.BOLD, 22));
        airline.setForeground(UIStyle.PRIMARY);
        airline.setBounds(25, 10, 300, 35);
        passCard.add(airline);
        
        JLabel boardingLabel = new JLabel("BOARDING PASS", SwingConstants.RIGHT);
        boardingLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        boardingLabel.setForeground(UIStyle.PRIMARY);
        boardingLabel.setBounds(400, 15, 260, 25);
        passCard.add(boardingLabel);
        
        // === LEFT SECTION: Passenger Details ===
        int y = 70, gap = 40, leftX = 30, valX = 180;
        
        passCard.add(smallLabel("PASSENGER NAME", leftX, y));
        tfname = bigValue();
        tfname.setBounds(leftX, y + 15, 300, 25);
        passCard.add(tfname);
        
        y += gap + 10;
        passCard.add(smallLabel("NATIONALITY", leftX, y));
        tfnationality = medValue();
        tfnationality.setBounds(leftX, y + 15, 150, 22);
        passCard.add(tfnationality);
        
        passCard.add(smallLabel("STATUS", 220, y));
        labelStatus = medValue();
        labelStatus.setForeground(UIStyle.SUCCESS);
        labelStatus.setBounds(220, y + 15, 120, 22);
        passCard.add(labelStatus);
        
        // Route section - big display
        y += gap + 15;
        passCard.add(smallLabel("FROM", leftX, y));
        lblsrc = new JLabel();
        lblsrc.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblsrc.setForeground(UIStyle.TEXT_PRIMARY);
        lblsrc.setBounds(leftX, y + 15, 180, 35);
        passCard.add(lblsrc);
        
        JLabel arrowLabel = new JLabel("→");
        arrowLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        arrowLabel.setForeground(UIStyle.GOLD);
        arrowLabel.setBounds(210, y + 15, 50, 35);
        passCard.add(arrowLabel);
        
        passCard.add(smallLabel("TO", 260, y));
        lbldest = new JLabel();
        lbldest.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lbldest.setForeground(UIStyle.TEXT_PRIMARY);
        lbldest.setBounds(260, y + 15, 200, 35);
        passCard.add(lbldest);
        
        // Flight details
        y += gap + 25;
        passCard.add(smallLabel("FLIGHT", leftX, y));
        labelfname = medValue();
        labelfname.setBounds(leftX, y + 15, 150, 22);
        passCard.add(labelfname);
        
        passCard.add(smallLabel("FLIGHT CODE", 200, y));
        labelfcode = medValue();
        labelfcode.setBounds(200, y + 15, 100, 22);
        passCard.add(labelfcode);
        
        passCard.add(smallLabel("DATE", 340, y));
        labeldate = medValue();
        labeldate.setBounds(340, y + 15, 150, 22);
        passCard.add(labeldate);
        
        passCard.add(smallLabel("FARE PAID", 500, y));
        labelPrice = medValue();
        labelPrice.setForeground(UIStyle.GOLD);
        labelPrice.setBounds(500, y + 15, 120, 22);
        passCard.add(labelPrice);
        
        // === RIGHT SECTION: Gate & Seat ===
        // Airline logo
        try {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/airindia.png"));
            Image i2 = i1.getImage().getScaledInstance(180, 130, Image.SCALE_SMOOTH);
            JLabel lblimage = new JLabel(new ImageIcon(i2));
            lblimage.setBounds(710, 55, 200, 140);
            passCard.add(lblimage);
        } catch (Exception e) {}
        
        // Seat & Gate
        Random random = new Random();
        String[] rows = {"A", "B", "C", "D", "E", "F"};
        
        passCard.add(smallLabel("SEAT", 730, 210));
        JLabel seatVal = new JLabel(String.valueOf(random.nextInt(30)+1) + rows[random.nextInt(6)], SwingConstants.CENTER);
        seatVal.setFont(new Font("Segoe UI", Font.BOLD, 36));
        seatVal.setForeground(UIStyle.GOLD);
        seatVal.setBounds(700, 230, 120, 45);
        passCard.add(seatVal);
        
        passCard.add(smallLabel("GATE", 730, 285));
        JLabel gateVal = new JLabel(rows[random.nextInt(3)] + String.valueOf(random.nextInt(15)+1), SwingConstants.CENTER);
        gateVal.setFont(new Font("Segoe UI", Font.BOLD, 36));
        gateVal.setForeground(UIStyle.ACCENT);
        gateVal.setBounds(700, 305, 120, 45);
        passCard.add(gateVal);
        
        // Barcode-like decoration
        JLabel barcode = new JLabel("||||| |||| ||||| || ||||| |||| ||||", SwingConstants.CENTER);
        barcode.setFont(new Font("Courier New", Font.BOLD, 14));
        barcode.setForeground(new Color(255, 255, 255, 80));
        barcode.setBounds(30, 350, 620, 20);
        passCard.add(barcode);
        
        container.add(passCard);
        mainPanel.add(container);
        
        setSize(1050, 530);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private JLabel smallLabel(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        lbl.setForeground(UIStyle.TEXT_SECONDARY);
        lbl.setBounds(x, y, 150, 14);
        return lbl;
    }
    
    private JLabel bigValue() {
        JLabel lbl = new JLabel();
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbl.setForeground(UIStyle.TEXT_PRIMARY);
        return lbl;
    }
    
    private JLabel medValue() {
        JLabel lbl = new JLabel();
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lbl.setForeground(UIStyle.TEXT_PRIMARY);
        return lbl;
    }
    
    public void actionPerformed(ActionEvent ae) {
        String pnr = tfpnr.getText().trim();
        if (pnr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a PNR number.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        DatabaseManager db = DatabaseManager.getInstance();
        HashMap<String, String> res = db.getReservationByPNR(pnr);
        
        if (res != null) {
            tfname.setText(res.get("name")); 
            tfnationality.setText(res.get("nationality")); 
            lblsrc.setText(res.get("src")); 
            lbldest.setText(res.get("des"));  
            labelfname.setText(res.get("flightname"));  
            labelfcode.setText(res.get("flightcode"));  
            labeldate.setText(res.get("ddate"));
            labelPrice.setText("₹ " + res.get("price"));
            labelStatus.setText(res.get("status"));
            passCard.setVisible(true);
            passCard.repaint();
        } else {
            passCard.setVisible(false);
            JOptionPane.showMessageDialog(this, 
                "No booking found with PNR: " + pnr + "\n\nPlease check the PNR number and try again.",
                "PNR Not Found", JOptionPane.WARNING_MESSAGE);                
        }
    }

    public static void main(String[] args) {
        new BoardingPass();
    }
}
