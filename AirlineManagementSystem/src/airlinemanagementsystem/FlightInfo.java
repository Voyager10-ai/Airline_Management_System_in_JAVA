package airlinemanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;

public class FlightInfo extends JFrame{
    
    public FlightInfo() {
        setTitle("Flight Information");
        
        JPanel mainPanel = UIStyle.createGradientPanel();
        mainPanel.setLayout(null);
        setContentPane(mainPanel);
        
        // Header
        JLabel icon = new JLabel("✈", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 30));
        icon.setForeground(UIStyle.ACCENT);
        icon.setBounds(0, 12, 1000, 35);
        mainPanel.add(icon);
        
        JLabel heading = UIStyle.createHeading("Available Flights");
        heading.setBounds(0, 45, 1000, 35);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(heading);
        
        JLabel subtext = new JLabel("Showing all available routes and prices", SwingConstants.CENTER);
        subtext.setFont(UIStyle.FONT_SMALL);
        subtext.setForeground(UIStyle.TEXT_SECONDARY);
        subtext.setBounds(0, 75, 1000, 20);
        mainPanel.add(subtext);
        
        // Table with all flight details
        String[] columns = {"Flight Code", "Airline", "Source", "Destination", "Departure", "Arrival", "Duration", "Price (₹)"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Non-editable
            }
        };
        
        DatabaseManager db = DatabaseManager.getInstance();
        for (HashMap<String, String> flight : db.flightTable) {
            model.addRow(new Object[]{
                flight.get("f_code"),
                flight.get("f_name"),
                flight.get("source"),
                flight.get("destination"),
                flight.get("departure"),
                flight.get("arrival"),
                flight.get("duration"),
                "₹ " + flight.get("price")
            });
        }
        
        JTable table = new JTable(model);
        UIStyle.styleTable(table);
        table.setAutoCreateRowSorter(true); // Enable sorting by clicking headers
        
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(25, 105, 950, 420);
        jsp.getViewport().setBackground(UIStyle.BG_CARD);
        jsp.setBorder(BorderFactory.createLineBorder(UIStyle.BORDER));
        mainPanel.add(jsp);
        
        // Footer info
        JLabel total = new JLabel("Total Flights: " + db.getTotalFlights() + "  |  Cities: " + db.getTotalCities(), SwingConstants.CENTER);
        total.setFont(UIStyle.FONT_LABEL);
        total.setForeground(UIStyle.ACCENT);
        total.setBounds(0, 535, 1000, 25);
        mainPanel.add(total);
        
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new FlightInfo();
    }
}
