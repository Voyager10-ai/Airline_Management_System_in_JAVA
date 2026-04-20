package airlinemanagementsystem;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

/**
 * Centralized UI styling for the Airline Management System.
 * Provides a modern, premium airline-themed look and feel.
 */
public class UIStyle {

    // === COLOR PALETTE ===
    public static final Color PRIMARY = new Color(15, 32, 65);       // Deep Navy
    public static final Color PRIMARY_LIGHT = new Color(25, 55, 109); // Medium Navy
    public static final Color ACCENT = new Color(0, 150, 199);       // Sky Blue
    public static final Color ACCENT_HOVER = new Color(0, 180, 230); // Lighter Sky Blue
    public static final Color GOLD = new Color(212, 175, 55);        // Gold accent
    public static final Color GOLD_LIGHT = new Color(240, 210, 100);
    public static final Color BG_DARK = new Color(18, 18, 30);       // Dark background
    public static final Color BG_CARD = new Color(30, 40, 65);       // Card background
    public static final Color BG_FIELD = new Color(40, 55, 85);      // Field background
    public static final Color TEXT_PRIMARY = new Color(240, 240, 255);
    public static final Color TEXT_SECONDARY = new Color(160, 175, 200);
    public static final Color SUCCESS = new Color(46, 204, 113);
    public static final Color DANGER = new Color(231, 76, 60);
    public static final Color BORDER = new Color(60, 80, 120);

    // === FONTS ===
    public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font FONT_SUBHEADING = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font FONT_LABEL = new Font("Segoe UI", Font.PLAIN, 15);
    public static final Font FONT_LABEL_BOLD = new Font("Segoe UI", Font.BOLD, 15);
    public static final Font FONT_FIELD = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_MENU = new Font("Segoe UI", Font.PLAIN, 14);

    // === STYLED COMPONENTS ===

    /** Creates a styled text field with rounded border */
    public static JTextField createStyledTextField(int columns) {
        JTextField field = new JTextField(columns) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_FIELD);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
                g2.dispose();
            }
        };
        field.setOpaque(false);
        field.setFont(FONT_FIELD);
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(ACCENT);
        field.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(10, BORDER),
            BorderFactory.createEmptyBorder(5, 12, 5, 12)
        ));
        return field;
    }

    /** Creates a styled password field */
    public static JPasswordField createStyledPasswordField(int columns) {
        JPasswordField field = new JPasswordField(columns) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_FIELD);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
                g2.dispose();
            }
        };
        field.setOpaque(false);
        field.setFont(FONT_FIELD);
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(ACCENT);
        field.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(10, BORDER),
            BorderFactory.createEmptyBorder(5, 12, 5, 12)
        ));
        return field;
    }

    /** Creates a primary styled button (sky blue) */
    public static JButton createPrimaryButton(String text) {
        return createButton(text, ACCENT, ACCENT_HOVER, Color.WHITE);
    }

    /** Creates a gold accent button */
    public static JButton createGoldButton(String text) {
        return createButton(text, GOLD, GOLD_LIGHT, PRIMARY);
    }

    /** Creates a danger/red button */
    public static JButton createDangerButton(String text) {
        return createButton(text, DANGER, new Color(255, 100, 80), Color.WHITE);
    }

    /** Creates a secondary/outline button */
    public static JButton createSecondaryButton(String text) {
        return createButton(text, BG_FIELD, PRIMARY_LIGHT, TEXT_PRIMARY);
    }

    private static JButton createButton(String text, Color bg, Color hoverBg, Color fg) {
        JButton button = new JButton(text) {
            private boolean hovering = false;

            {
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { hovering = true; repaint(); }
                    public void mouseExited(MouseEvent e) { hovering = false; repaint(); }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(hovering ? hoverBg : bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setFont(FONT_BUTTON);
        button.setForeground(fg);
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    /** Creates a styled label */
    public static JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_LABEL);
        label.setForeground(TEXT_SECONDARY);
        return label;
    }

    /** Creates a heading label */
    public static JLabel createHeading(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_HEADING);
        label.setForeground(GOLD);
        return label;
    }

    /** Creates a subheading label */
    public static JLabel createSubheading(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_SUBHEADING);
        label.setForeground(ACCENT);
        return label;
    }

    /** Creates a value display label (for showing fetched data) */
    public static JLabel createValueLabel() {
        JLabel label = new JLabel();
        label.setFont(FONT_LABEL_BOLD);
        label.setForeground(TEXT_PRIMARY);
        return label;
    }

    /** Creates a styled radio button */
    public static JRadioButton createRadioButton(String text) {
        JRadioButton rb = new JRadioButton(text);
        rb.setFont(FONT_LABEL);
        rb.setForeground(TEXT_PRIMARY);
        rb.setOpaque(false);
        rb.setFocusPainted(false);
        return rb;
    }

    /** Creates a styled combo box */
    public static JComboBox<String> createComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setFont(FONT_FIELD);
        combo.setBackground(BG_FIELD);
        combo.setForeground(TEXT_PRIMARY);
        combo.setBorder(new RoundedBorder(10, BORDER));
        return combo;
    }

    /** Styles a JTable for modern look */
    public static void styleTable(JTable table) {
        table.setFont(FONT_FIELD);
        table.setForeground(TEXT_PRIMARY);
        table.setBackground(BG_CARD);
        table.setGridColor(BORDER);
        table.setRowHeight(35);
        table.setSelectionBackground(ACCENT);
        table.setSelectionForeground(Color.WHITE);
        table.setShowGrid(true);
        table.setIntercellSpacing(new Dimension(1, 1));

        // Style header
        table.getTableHeader().setFont(FONT_LABEL_BOLD);
        table.getTableHeader().setBackground(PRIMARY);
        table.getTableHeader().setForeground(GOLD);
        table.getTableHeader().setBorder(BorderFactory.createLineBorder(BORDER));
        table.getTableHeader().setPreferredSize(new Dimension(0, 40));
    }

    /** Creates a gradient panel background */
    public static JPanel createGradientPanel() {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gp = new GradientPaint(0, 0, BG_DARK, getWidth(), getHeight(), PRIMARY);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
    }

    /** Styles a JMenuBar */
    public static void styleMenuBar(JMenuBar menubar) {
        menubar.setBackground(PRIMARY);
        menubar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        menubar.setOpaque(true);
    }

    /** Styles a JMenu */
    public static void styleMenu(JMenu menu) {
        menu.setFont(FONT_MENU);
        menu.setForeground(TEXT_PRIMARY);
        menu.setOpaque(false);
    }

    /** Styles a JMenuItem */
    public static void styleMenuItem(JMenuItem item) {
        item.setFont(FONT_MENU);
        item.setForeground(TEXT_PRIMARY);
        item.setBackground(PRIMARY_LIGHT);
        item.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    }

    /** Apply global Look and Feel tweaks */
    public static void applyGlobalStyle() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            UIManager.put("Panel.background", BG_DARK);
            UIManager.put("OptionPane.background", BG_CARD);
            UIManager.put("OptionPane.messageForeground", TEXT_PRIMARY);
            UIManager.put("OptionPane.messageFont", FONT_LABEL);
            UIManager.put("Button.font", FONT_BUTTON);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // === CUSTOM BORDER ===
    static class RoundedBorder extends AbstractBorder {
        private int radius;
        private Color color;

        RoundedBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(4, 8, 4, 8);
        }
    }
}
