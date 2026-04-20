package airlinemanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class JourneyDetails extends JFrame implements ActionListener{
    JTable table;
    JTextField pnr;
    JButton show, showAll;
    DefaultTableModel model;
    
    public JourneyDetails() {
        setTitle("Journey Details");
        
        JPanel mainPanel = UIStyle.createGradientPanel();
        mainPanel.setLayout(null);
        setContentPane(mainPanel);
        
        // Header
        JLabel icon = new JLabel("📋", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 30));
        icon.setBounds(0, 10, 1000, 35);
        mainPanel.add(icon);
        
        JLabel heading = UIStyle.createHeading("Journey Details");
        heading.setBounds(0, 42, 1000, 35);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(heading);
        
        // Search bar
        JLabel lblpnr = UIStyle.createLabel("PNR Number");
        lblpnr.setBounds(50, 100, 120, 25);
        mainPanel.add(lblpnr);
        
        pnr = UIStyle.createStyledTextField(15);
        pnr.setBounds(180, 95, 220, 38);
        mainPanel.add(pnr);
        
        show = UIStyle.createPrimaryButton("🔍  Search PNR");
        show.setBounds(420, 95, 170, 38);
        show.addActionListener(this);
        mainPanel.add(show);
        
        showAll = UIStyle.createSecondaryButton("📋  Show All Bookings");
        showAll.setBounds(610, 95, 210, 38);
        showAll.addActionListener(this);
        mainPanel.add(showAll);
        
        // Table
        String[] columns = {"PNR", "Ticket", "Passenger", "Flight", "Code", "From", "To", "Date", "Price (₹)", "Status"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        UIStyle.styleTable(table);
        table.setAutoCreateRowSorter(true);
        
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(25, 150, 950, 320);
        jsp.getViewport().setBackground(UIStyle.BG_CARD);
        jsp.setBorder(BorderFactory.createLineBorder(UIStyle.BORDER));
        mainPanel.add(jsp);
        
        // Stats
        DatabaseManager db = DatabaseManager.getInstance();
        JLabel stats = new JLabel("Total Active Bookings: " + db.getTotalBookings(), SwingConstants.CENTER);
        stats.setFont(UIStyle.FONT_LABEL);
        stats.setForeground(UIStyle.ACCENT);
        stats.setBounds(0, 485, 1000, 25);
        mainPanel.add(stats);
        
        setSize(1000, 550);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        DatabaseManager db = DatabaseManager.getInstance();
        model.setRowCount(0);
        
        if (ae.getSource() == show) {
            String pnrText = pnr.getText().trim();
            if (pnrText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a PNR number.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            HashMap<String, String> res = db.getReservationByPNR(pnrText);
            if (res != null) {
                addReservationRow(res);
            } else {
                JOptionPane.showMessageDialog(this, "No booking found with PNR: " + pnrText, "Not Found", JOptionPane.INFORMATION_MESSAGE);
            }
        } else if (ae.getSource() == showAll) {
            if (db.reservationTable.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No bookings found.\nBook a flight first to see journey details here.", "No Bookings", JOptionPane.INFORMATION_MESSAGE);
            } else {
                for (HashMap<String, String> res : db.reservationTable) {
                    addReservationRow(res);
                }
            }
        }
    }
    
    private void addReservationRow(HashMap<String, String> res) {
        model.addRow(new Object[]{
            res.get("PNR"), res.get("TIC"), res.get("name"),
            res.get("flightname"), res.get("flightcode"),
            res.get("src"), res.get("des"), res.get("ddate"),
            "₹ " + res.get("price"),
            res.get("status")
        });
    }

    public static void main(String[] args) {
        new JourneyDetails();
    }
}
