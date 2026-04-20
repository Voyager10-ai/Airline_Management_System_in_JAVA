package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Home extends JFrame implements ActionListener{
    
    public Home() {
        setTitle("Airline Management System - Dashboard");
        
        JPanel mainPanel = UIStyle.createGradientPanel();
        mainPanel.setLayout(new BorderLayout());
        setContentPane(mainPanel);
        
        // Background image with dark overlay
        JLabel image = null;
        try {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/front.jpg"));
            Image scaled = i1.getImage().getScaledInstance(1600, 800, Image.SCALE_SMOOTH);
            image = new JLabel(new ImageIcon(scaled));
        } catch (Exception e) {
            image = new JLabel();
        }
        image.setLayout(new BorderLayout());
        
        JPanel overlay = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(new Color(15, 32, 65, 180));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        overlay.setOpaque(false);
        overlay.setLayout(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setOpaque(false);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));
        
        JLabel planeIcon = new JLabel("✈", SwingConstants.CENTER);
        planeIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 50));
        planeIcon.setForeground(UIStyle.ACCENT);
        planeIcon.setAlignmentX(Component.CENTER_ALIGNMENT);
        headerPanel.add(planeIcon);
        
        JLabel heading = new JLabel("AIR INDIA WELCOMES YOU", SwingConstants.CENTER);
        heading.setForeground(UIStyle.GOLD);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 42));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        headerPanel.add(heading);
        
        JLabel tagline = new JLabel("Your Trusted Partner in the Skies", SwingConstants.CENTER);
        tagline.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        tagline.setForeground(UIStyle.TEXT_SECONDARY);
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);
        headerPanel.add(tagline);
        
        overlay.add(headerPanel, BorderLayout.NORTH);
        
        // Live stats cards
        DatabaseManager db = DatabaseManager.getInstance();
        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 80));
        
        centerPanel.add(createInfoCard("✈", String.valueOf(db.getTotalFlights()), "Available Flights"));
        centerPanel.add(createInfoCard("👤", String.valueOf(db.getTotalPassengers()), "Registered Passengers"));
        centerPanel.add(createInfoCard("🎫", String.valueOf(db.getTotalBookings()), "Active Bookings"));
        centerPanel.add(createInfoCard("🌍", String.valueOf(db.getTotalCities()), "Cities Covered"));
        
        overlay.add(centerPanel, BorderLayout.CENTER);
        
        // Quick actions panel
        JPanel quickActions = new JPanel();
        quickActions.setOpaque(false);
        quickActions.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 0));
        quickActions.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        
        JButton btnBook = UIStyle.createGoldButton("🎫  Quick Book Flight");
        btnBook.setPreferredSize(new Dimension(220, 45));
        btnBook.addActionListener(e -> new BookFlight());
        quickActions.add(btnBook);
        
        JButton btnAdd = UIStyle.createPrimaryButton("👤  Add Passenger");
        btnAdd.setPreferredSize(new Dimension(200, 45));
        btnAdd.addActionListener(e -> new AddCustomer());
        quickActions.add(btnAdd);
        
        JButton btnFlights = UIStyle.createSecondaryButton("✈  View Flights");
        btnFlights.setPreferredSize(new Dimension(180, 45));
        btnFlights.addActionListener(e -> new FlightInfo());
        quickActions.add(btnFlights);
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.add(quickActions);
        
        JLabel footer = new JLabel("© 2026 Airline Management System  |  Classroom Project by Pradnyesh", SwingConstants.CENTER);
        footer.setFont(UIStyle.FONT_SMALL);
        footer.setForeground(UIStyle.TEXT_SECONDARY);
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        bottomPanel.add(footer);
        
        overlay.add(bottomPanel, BorderLayout.SOUTH);
        
        image.add(overlay);
        mainPanel.add(image, BorderLayout.CENTER);
        
        // Styled menu bar
        JMenuBar menubar = new JMenuBar();
        menubar.setBackground(UIStyle.PRIMARY);
        menubar.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, UIStyle.GOLD));
        menubar.setOpaque(true);
        
        JLabel menuLogo = new JLabel("  ✈ AMS  ");
        menuLogo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        menuLogo.setForeground(UIStyle.GOLD);
        menubar.add(menuLogo);
        menubar.add(Box.createHorizontalStrut(20));
        
        JMenu details = new JMenu("  Details  ");
        UIStyle.styleMenu(details);
        menubar.add(details);
        
        addMenuItem(details, "✈  Flight Details", "Flight Details");
        addMenuItem(details, "👤  Add Customer", "Add Customer Details");
        addMenuItem(details, "🎫  Book Flight", "Book Flight");
        addMenuItem(details, "📋  Journey Details", "Journey Details");
        addMenuItem(details, "❌  Cancel Ticket", "Cancel Ticket");
        
        JMenu ticket = new JMenu("  Ticket  ");
        UIStyle.styleMenu(ticket);
        menubar.add(ticket);
        addMenuItem(ticket, "🎟  Boarding Pass", "Boarding Pass");
        
        // Logout
        menubar.add(Box.createHorizontalGlue());
        JMenu account = new JMenu("  Logout  ");
        UIStyle.styleMenu(account);
        JMenuItem logout = new JMenuItem("🔓  Sign Out");
        UIStyle.styleMenuItem(logout);
        logout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Confirm Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new Login();
            }
        });
        account.add(logout);
        menubar.add(account);
        
        setJMenuBar(menubar);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    private void addMenuItem(JMenu menu, String label, String command) {
        JMenuItem item = new JMenuItem(label);
        UIStyle.styleMenuItem(item);
        item.setActionCommand(command);
        item.addActionListener(this);
        menu.add(item);
    }
    
    private JPanel createInfoCard(String emoji, String value, String label) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(30, 40, 65, 200));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(UIStyle.BORDER);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 20, 20);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(200, 180));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));
        
        JLabel iconLabel = new JLabel(emoji, SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(iconLabel);
        card.add(Box.createVerticalStrut(10));
        
        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        valueLabel.setForeground(UIStyle.GOLD);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(valueLabel);
        card.add(Box.createVerticalStrut(5));
        
        JLabel labelText = new JLabel(label, SwingConstants.CENTER);
        labelText.setFont(UIStyle.FONT_SMALL);
        labelText.setForeground(UIStyle.TEXT_SECONDARY);
        labelText.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(labelText);
        
        return card;
    }
    
    public void actionPerformed(ActionEvent ae) {
        String text = ae.getActionCommand();
        
        if (text.equals("Add Customer Details")) {
            new AddCustomer();
        } else if (text.equals("Flight Details")) {
            new FlightInfo();
        } else if (text.equals("Book Flight")) {
            new BookFlight();
        } else if (text.equals("Journey Details")) {
            new JourneyDetails();
        } else if (text.equals("Cancel Ticket")) {
            new Cancel();
        } else if (text.equals("Boarding Pass")) {
            new BoardingPass();
        }
    }
    
    public static void main(String[] args) {
        new Home();
    }
}
