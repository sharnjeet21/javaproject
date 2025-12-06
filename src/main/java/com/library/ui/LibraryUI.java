package com.library.ui;

import com.library.db.DatabaseManager;
import javax.swing.*;
import java.awt.*;

public class LibraryUI extends JFrame {
    private DatabaseManager dbManager;
    private JTabbedPane tabbedPane;
    private DashboardPanel dashboardPanel;
    private BooksPanel booksPanel;
    private MembersPanel membersPanel;
    private TransactionsPanel transactionsPanel;
    
    public LibraryUI() {
        dbManager = new DatabaseManager();
        initUI();
    }
    
    private void initUI() {
        setTitle("Library Management System");
        setSize(1400, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Set application icon
        try {
            // Try to load icon from multiple locations
            java.net.URL iconURL = getClass().getResource("/icon-64.png");
            if (iconURL == null) {
                // Try loading from file system
                java.io.File iconFile = new java.io.File("icon-64.png");
                if (iconFile.exists()) {
                    setIconImage(javax.imageio.ImageIO.read(iconFile));
                }
            } else {
                setIconImage(javax.imageio.ImageIO.read(iconURL));
            }
        } catch (Exception e) {
            System.out.println("Could not load application icon: " + e.getMessage());
        }
        
        // Set modern look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(41, 128, 185));
        headerPanel.setPreferredSize(new Dimension(getWidth(), 70));
        
        JLabel titleLabel = new JLabel("📚 Library Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
        
        JLabel subtitleLabel = new JLabel("Manage Books, Members & Transactions");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(236, 240, 241));
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
        
        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setBackground(new Color(41, 128, 185));
        titlePanel.add(titleLabel);
        titlePanel.add(subtitleLabel);
        
        headerPanel.add(titlePanel, BorderLayout.WEST);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Tabbed Pane
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabbedPane.setBackground(Color.WHITE);
        
        dashboardPanel = new DashboardPanel(dbManager);
        booksPanel = new BooksPanel(dbManager, this);
        membersPanel = new MembersPanel(dbManager, this);
        transactionsPanel = new TransactionsPanel(dbManager, this);
        
        tabbedPane.addTab("  Dashboard  ", dashboardPanel);
        tabbedPane.addTab("  Books  ", booksPanel);
        tabbedPane.addTab("  Members  ", membersPanel);
        tabbedPane.addTab("  Transactions  ", transactionsPanel);
        
        add(tabbedPane, BorderLayout.CENTER);
        
        // Footer
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(new Color(52, 73, 94));
        footerPanel.setPreferredSize(new Dimension(getWidth(), 35));
        
        JLabel footerLabel = new JLabel("© 2024 Library Management System | Developed for College Project");
        footerLabel.setForeground(Color.WHITE);
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footerPanel.add(footerLabel);
        
        add(footerPanel, BorderLayout.SOUTH);
    }
    
    public void refreshDashboard() {
        dashboardPanel.refresh();
    }
    
    public DatabaseManager getDbManager() {
        return dbManager;
    }
}
