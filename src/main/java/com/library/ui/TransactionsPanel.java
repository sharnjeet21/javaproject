package com.library.ui;

import com.library.db.DatabaseManager;
import com.library.model.Book;
import com.library.model.Member;
import com.library.model.Transaction;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class TransactionsPanel extends JPanel {
    private DatabaseManager dbManager;
    private LibraryUI parentFrame;
    private JTable transactionTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> bookCombo, memberCombo;
    
    public TransactionsPanel(DatabaseManager dbManager, LibraryUI parentFrame) {
        this.dbManager = dbManager;
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout(5, 5));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initComponents();
        loadTransactions();
    }
    
    private JTextField searchField;
    
    private void initComponents() {
        // Top Panel with Search
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        JLabel searchLabel = new JLabel("🔍 Search:");
        searchLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JButton searchBtn = new ModernButton("Search", new Color(52, 152, 219));
        searchBtn.addActionListener(e -> searchTransactions());
        
        JButton refreshBtn = new ModernButton("Refresh All", new Color(149, 165, 166));
        refreshBtn.addActionListener(e -> {
            loadTransactions();
            loadAvailableBooks();
            loadMembers();
            searchField.setText("");
        });
        
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(refreshBtn);
        
        topPanel.add(searchPanel, BorderLayout.WEST);
        add(topPanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"ID", "Book", "Member", "Issue Date", "Due Date", "Return Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        transactionTable = new JTable(tableModel);
        transactionTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        transactionTable.setRowHeight(30);
        transactionTable.setSelectionBackground(new Color(231, 76, 60));
        transactionTable.setSelectionForeground(Color.WHITE);
        transactionTable.setGridColor(new Color(230, 230, 230));
        
        JTableHeader header = transactionTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(52, 73, 94));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 35));
        
        JScrollPane scrollPane = new JScrollPane(transactionTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230), 1));
        add(scrollPane, BorderLayout.CENTER);
        
        // Input Panel - Compact horizontal layout
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        Font labelFont = new Font("Segoe UI", Font.BOLD, 12);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 12);
        
        // Book Selection
        JLabel bookLabel = new JLabel("Select Book:");
        bookLabel.setFont(labelFont);
        inputPanel.add(bookLabel);
        
        bookCombo = new JComboBox<>();
        bookCombo.setFont(fieldFont);
        bookCombo.setPreferredSize(new Dimension(250, 30));
        loadAvailableBooks();
        inputPanel.add(bookCombo);
        
        // Member Selection
        JLabel memberLabel = new JLabel("Select Member:");
        memberLabel.setFont(labelFont);
        inputPanel.add(memberLabel);
        
        memberCombo = new JComboBox<>();
        memberCombo.setFont(fieldFont);
        memberCombo.setPreferredSize(new Dimension(200, 30));
        loadMembers();
        inputPanel.add(memberCombo);
        
        // Buttons
        JButton issueBtn = new ModernButton("Issue Book", new Color(46, 204, 113));
        issueBtn.setPreferredSize(new Dimension(100, 30));
        issueBtn.addActionListener(e -> issueBook());
        inputPanel.add(issueBtn);
        
        JButton returnBtn = new ModernButton("Return Book", new Color(52, 152, 219));
        returnBtn.setPreferredSize(new Dimension(110, 30));
        returnBtn.addActionListener(e -> returnBook());
        inputPanel.add(returnBtn);
        
        add(inputPanel, BorderLayout.SOUTH);
    }
    
    private void searchTransactions() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadTransactions();
            return;
        }
        try {
            tableModel.setRowCount(0);
            for (Transaction trans : dbManager.getAllTransactions()) {
                if (trans.getBookTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                    trans.getMemberName().toLowerCase().contains(keyword.toLowerCase()) ||
                    trans.getStatus().toLowerCase().contains(keyword.toLowerCase())) {
                    
                    tableModel.addRow(new Object[]{
                        trans.getId(),
                        trans.getBookTitle(),
                        trans.getMemberName(),
                        trans.getIssueDate(),
                        trans.getDueDate(),
                        trans.getReturnDate() != null ? trans.getReturnDate() : "Not Returned",
                        trans.getStatus()
                    });
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error searching transactions: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadTransactions() {
        try {
            tableModel.setRowCount(0);
            for (Transaction trans : dbManager.getAllTransactions()) {
                tableModel.addRow(new Object[]{
                    trans.getId(),
                    trans.getBookTitle(),
                    trans.getMemberName(),
                    trans.getIssueDate(),
                    trans.getDueDate(),
                    trans.getReturnDate() != null ? trans.getReturnDate() : "Not Returned",
                    trans.getStatus()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading transactions: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadAvailableBooks() {
        try {
            bookCombo.removeAllItems();
            for (Book book : dbManager.getAllBooks()) {
                if (book.getAvailableQuantity() > 0) {
                    bookCombo.addItem(book.getId() + " - " + book.getTitle() + " (Available: " + 
                        book.getAvailableQuantity() + ")");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void loadMembers() {
        try {
            memberCombo.removeAllItems();
            for (Member member : dbManager.getAllMembers()) {
                memberCombo.addItem(member.getId() + " - " + member.getName() + " (" + 
                    member.getMembershipId() + ")");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void issueBook() {
        if (bookCombo.getSelectedItem() == null || memberCombo.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select both book and member", 
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            String bookStr = bookCombo.getSelectedItem().toString();
            String memberStr = memberCombo.getSelectedItem().toString();
            
            int bookId = Integer.parseInt(bookStr.split(" - ")[0]);
            int memberId = Integer.parseInt(memberStr.split(" - ")[0]);
            
            dbManager.issueBook(bookId, memberId);
            loadTransactions();
            loadAvailableBooks();
            parentFrame.refreshDashboard();
            
            JOptionPane.showMessageDialog(this, 
                "Book issued successfully!\nDue date: " + LocalDate.now().plusDays(14), 
                "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error issuing book: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void returnBook() {
        int row = transactionTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a transaction to return", 
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String status = tableModel.getValueAt(row, 6).toString();
        if (status.equals("RETURNED")) {
            JOptionPane.showMessageDialog(this, "This book has already been returned", 
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            int transId = (int) tableModel.getValueAt(row, 0);
            
            dbManager.returnBook(transId);
            loadTransactions();
            loadAvailableBooks();
            parentFrame.refreshDashboard();
            
            JOptionPane.showMessageDialog(this, "Book returned successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error returning book: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
