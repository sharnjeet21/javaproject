package com.library.ui;

import com.library.db.DatabaseManager;
import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class DashboardPanel extends JPanel {
    private DatabaseManager dbManager;
    
    public DashboardPanel(DatabaseManager dbManager) {
        this.dbManager = dbManager;
        setLayout(new GridLayout(2, 2, 20, 20));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        initComponents();
    }
    
    private void initComponents() {
        try {
            add(createStatCard("Total Books", String.valueOf(dbManager.getTotalBooks()), 
                new Color(52, 152, 219), "📚"));
            add(createStatCard("Available Books", String.valueOf(dbManager.getAvailableBooks()), 
                new Color(46, 204, 113), "✓"));
            add(createStatCard("Total Members", String.valueOf(dbManager.getTotalMembers()), 
                new Color(155, 89, 182), "👥"));
            add(createStatCard("Issued Books", String.valueOf(dbManager.getIssuedBooks()), 
                new Color(231, 76, 60), "📖"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private JPanel createStatCard(String title, String value, Color color, String icon) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(10, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        iconLabel.setForeground(color);
        
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        titleLabel.setForeground(new Color(100, 100, 100));
        
        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        valueLabel.setForeground(color);
        
        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 0, 5));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.add(iconLabel);
        centerPanel.add(valueLabel);
        centerPanel.add(titleLabel);
        
        card.add(centerPanel, BorderLayout.CENTER);
        return card;
    }
    
    public void refresh() {
        removeAll();
        initComponents();
        revalidate();
        repaint();
    }
}
