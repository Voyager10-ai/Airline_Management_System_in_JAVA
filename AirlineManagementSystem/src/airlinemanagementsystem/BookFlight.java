package airlinemanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class BookFlight extends JFrame implements ActionListener{
    
    JTextField tfaadhar, dateField;
    JLabel tfname, tfnationality, tfaddress, labelgender, labelfname, labelfcode, labelPrice;
    JButton bookflight, fetchButton, searchFlights;
    JComboBox<String> source, destination;
    JTable flightResultsTable;
    DefaultTableModel flightModel;
    String selectedPrice = "0";
    
    public BookFlight() {
        setTitle("Book Flight");
        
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
        card.setPreferredSize(new Dimension(1000, 700));
        
        // Header
        JLabel icon = new JLabel("🎫", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        icon.setBounds(0, 8, 1000, 38);
        card.add(icon);
        
        JLabel heading = UIStyle.createHeading("Book Your Flight");
        heading.setBounds(0, 42, 1000, 35);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(heading);
        
        // === STEP 1: Passenger Lookup ===
        JLabel step1 = UIStyle.createSubheading("Step 1: Enter Passenger Details");
        step1.setBounds(40, 85, 400, 25);
        card.add(step1);
        
        int leftX = 40, fieldX = 200, y = 118, gap = 42, fieldW = 200, fieldH = 35;
        
        card.add(posLabel("Aadhar Number", leftX, y));
        tfaadhar = UIStyle.createStyledTextField(15);
        tfaadhar.setBounds(fieldX, y, fieldW, fieldH);
        card.add(tfaadhar);
        fetchButton = UIStyle.createPrimaryButton("Fetch Passenger");
        fetchButton.setBounds(fieldX + fieldW + 10, y, 160, fieldH);
        fetchButton.addActionListener(this);
        card.add(fetchButton);
        
        y += gap;
        card.add(posLabel("Name", leftX, y));
        tfname = UIStyle.createValueLabel();
        tfname.setBounds(fieldX, y, 300, 22);
        card.add(tfname);
        
        y += gap - 10;
        card.add(posLabel("Nationality", leftX, y));
        tfnationality = UIStyle.createValueLabel();
        tfnationality.setBounds(fieldX, y, 200, 22);
        card.add(tfnationality);
        
        card.add(posLabel("Gender", 420, y));
        labelgender = UIStyle.createValueLabel();
        labelgender.setBounds(520, y, 100, 22);
        card.add(labelgender);
        
        y += gap - 10;
        card.add(posLabel("Address", leftX, y));
        tfaddress = UIStyle.createValueLabel();
        tfaddress.setBounds(fieldX, y, 400, 22);
        card.add(tfaddress);
        
        // === STEP 2: Search Flights ===
        y += gap + 5;
        JLabel step2 = UIStyle.createSubheading("Step 2: Search Available Flights");
        step2.setBounds(40, y, 400, 25);
        card.add(step2);
        
        y += 30;
        DatabaseManager db = DatabaseManager.getInstance();
        Set<String> cities = db.getAllCities();
        String[] cityArray = cities.toArray(new String[0]);
        
        card.add(posLabel("From", leftX, y));
        source = UIStyle.createComboBox(cityArray);
        source.setBounds(fieldX, y, 160, fieldH);
        card.add(source);
        
        card.add(posLabel("To", 380, y));
        destination = UIStyle.createComboBox(cityArray);
        destination.setBounds(420, y, 160, fieldH);
        card.add(destination);
        
        searchFlights = UIStyle.createPrimaryButton("🔍 Search");
        searchFlights.setBounds(600, y, 130, fieldH);
        searchFlights.addActionListener(this);
        card.add(searchFlights);
        
        // Flight results table
        y += gap + 5;
        String[] cols = {"Select", "Flight", "Airline", "Departure", "Arrival", "Duration", "Price (₹)"};
        flightModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        flightResultsTable = new JTable(flightModel);
        UIStyle.styleTable(flightResultsTable);
        flightResultsTable.setRowHeight(30);
        flightResultsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane jsp = new JScrollPane(flightResultsTable);
        jsp.setBounds(40, y, 920, 120);
        jsp.getViewport().setBackground(UIStyle.BG_CARD);
        jsp.setBorder(BorderFactory.createLineBorder(UIStyle.BORDER));
        card.add(jsp);
        
        // === STEP 3: Confirm Booking ===
        y += 135;
        JLabel step3 = UIStyle.createSubheading("Step 3: Confirm & Book");
        step3.setBounds(40, y, 400, 25);
        card.add(step3);
        
        y += 30;
        card.add(posLabel("Selected Flight", leftX, y));
        labelfname = UIStyle.createValueLabel();
        labelfname.setBounds(fieldX, y, 200, 22);
        card.add(labelfname);
        
        card.add(posLabel("Code", 420, y));
        labelfcode = UIStyle.createValueLabel();
        labelfcode.setBounds(480, y, 100, 22);
        card.add(labelfcode);
        
        card.add(posLabel("Price", 600, y));
        labelPrice = UIStyle.createValueLabel();
        labelPrice.setForeground(UIStyle.SUCCESS);
        labelPrice.setFont(new Font("Segoe UI", Font.BOLD, 18));
        labelPrice.setBounds(660, y - 3, 150, 28);
        card.add(labelPrice);
        
        y += gap;
        card.add(posLabel("Travel Date", leftX, y));
        dateField = UIStyle.createStyledTextField(12);
        dateField.setText("2026-04-20");
        dateField.setBounds(fieldX, y, 160, fieldH);
        card.add(dateField);
        
        JLabel dateHint = new JLabel("Format: YYYY-MM-DD");
        dateHint.setFont(UIStyle.FONT_SMALL);
        dateHint.setForeground(UIStyle.TEXT_SECONDARY);
        dateHint.setBounds(fieldX + 170, y + 8, 150, 18);
        card.add(dateHint);
        
        // Book button
        bookflight = UIStyle.createGoldButton("✈  CONFIRM BOOKING");
        bookflight.setBounds(350, 650, 300, 42);
        bookflight.addActionListener(this);
        card.add(bookflight);
        
        // Image
        try {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/details.jpg"));
            Image i2 = i1.getImage().getScaledInstance(280, 200, Image.SCALE_SMOOTH);
            JLabel lblimage = new JLabel(new ImageIcon(i2));
            lblimage.setBounds(700, 85, 280, 200);
            card.add(lblimage);
        } catch (Exception e) {}
        
        mainPanel.add(card);
        setSize(1080, 790);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private JLabel posLabel(String text, int x, int y) {
        JLabel lbl = UIStyle.createLabel(text);
        lbl.setBounds(x, y, 150, 25);
        return lbl;
    }
    
    public void actionPerformed(ActionEvent ae) {
        DatabaseManager db = DatabaseManager.getInstance();
        
        if (ae.getSource() == fetchButton) {
            String aadhar = tfaadhar.getText().trim();
            if (aadhar.isEmpty() || aadhar.length() != 12) {
                JOptionPane.showMessageDialog(this, "Please enter a valid 12-digit Aadhar number.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            HashMap<String, String> passenger = db.getPassengerByAadhar(aadhar);
            if (passenger != null) {
                tfname.setText(passenger.get("name")); 
                tfnationality.setText(passenger.get("nationality")); 
                tfaddress.setText(passenger.get("address"));
                labelgender.setText(passenger.get("gender"));
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No passenger found with this Aadhar number.\nPlease register the customer first via 'Add Customer Details'.", 
                    "Passenger Not Found", JOptionPane.WARNING_MESSAGE);                
            }
        } else if (ae.getSource() == searchFlights) {
            String src = (String) source.getSelectedItem();
            String dest = (String) destination.getSelectedItem();
            
            if (src.equals(dest)) {
                JOptionPane.showMessageDialog(this, "Source and Destination cannot be the same!", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            ArrayList<HashMap<String, String>> flights = db.getFlightsByRoute(src, dest);
            flightModel.setRowCount(0);
            
            if (flights.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No flights available on this route.\nTry a different Source/Destination.", "No Flights", JOptionPane.INFORMATION_MESSAGE);
            } else {
                for (HashMap<String, String> f : flights) {
                    flightModel.addRow(new Object[]{
                        "→", f.get("f_code"), f.get("f_name"),
                        f.get("departure"), f.get("arrival"), f.get("duration"),
                        "₹ " + f.get("price")
                    });
                }
            }
            
            // Auto-select first flight row
            if (flightResultsTable.getRowCount() > 0) {
                flightResultsTable.setRowSelectionInterval(0, 0);
                selectFlightFromTable();
            }
            
            // Listen for row selection changes
            flightResultsTable.getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) selectFlightFromTable();
            });
            
        } else if (ae.getSource() == bookflight) {
            // Validate all fields
            if (tfname.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fetch a passenger first (Step 1).", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (labelfname.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please search and select a flight (Step 2).", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String travelDate = dateField.getText().trim();
            if (travelDate.isEmpty() || !travelDate.matches("\\d{4}-\\d{2}-\\d{2}")) {
                JOptionPane.showMessageDialog(this, "Please enter a valid date (YYYY-MM-DD).", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Confirmation dialog
            String src = (String) source.getSelectedItem();
            String dest = (String) destination.getSelectedItem();
            int confirm = JOptionPane.showConfirmDialog(this,
                "BOOKING SUMMARY\n\n" +
                "Passenger: " + tfname.getText() + "\n" +
                "Flight: " + labelfname.getText() + " (" + labelfcode.getText() + ")\n" +
                "Route: " + src + " → " + dest + "\n" +
                "Date: " + travelDate + "\n" +
                "Price: ₹" + selectedPrice + "\n\n" +
                "Confirm this booking?",
                "Confirm Booking", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                String pnr = db.addReservation(
                    tfaadhar.getText(), tfname.getText(), tfnationality.getText(),
                    labelfname.getText(), labelfcode.getText(), src, dest, travelDate, selectedPrice);
                
                JOptionPane.showMessageDialog(this, 
                    "✈ BOOKING CONFIRMED!\n\n" +
                    "PNR Number: " + pnr + "\n" +
                    "Flight: " + labelfname.getText() + "\n" +
                    "Route: " + src + " → " + dest + "\n" +
                    "Date: " + travelDate + "\n" +
                    "Amount Paid: ₹" + selectedPrice + "\n\n" +
                    "Please save your PNR number for future reference.",
                    "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            }
        }
    }
    
    private void selectFlightFromTable() {
        int row = flightResultsTable.getSelectedRow();
        if (row >= 0) {
            labelfcode.setText((String)flightModel.getValueAt(row, 1));
            labelfname.setText((String)flightModel.getValueAt(row, 2));
            String priceStr = (String)flightModel.getValueAt(row, 6);
            selectedPrice = priceStr.replace("₹ ", "").trim();
            labelPrice.setText("₹ " + selectedPrice);
        }
    }

    public static void main(String[] args) {
        new BookFlight();
    }
}
