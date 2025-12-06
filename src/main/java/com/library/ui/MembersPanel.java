package com.library.ui;

import com.library.db.DatabaseManager;
import com.library.model.Member;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.SQLException;

public class MembersPanel extends JPanel {
    private DatabaseManager dbManager;
    private LibraryUI parentFrame;
    private JTable memberTable;
    private DefaultTableModel tableModel;
    private JTextField nameField, emailField, phoneField, membershipIdField;
    
    public MembersPanel(DatabaseManager dbManager, LibraryUI parentFrame) {
        this.dbManager = dbManager;
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout(5, 5));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initComponents();
        loadMembers();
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
        searchBtn.addActionListener(e -> searchMembers());
        
        JButton refreshBtn = new ModernButton("Refresh", new Color(149, 165, 166));
        refreshBtn.addActionListener(e -> loadMembers());
        
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(refreshBtn);
        
        topPanel.add(searchPanel, BorderLayout.WEST);
        add(topPanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"ID", "Name", "Email", "Phone", "Membership ID", "Join Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        memberTable = new JTable(tableModel);
        memberTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        memberTable.setRowHeight(30);
        memberTable.setSelectionBackground(new Color(155, 89, 182));
        memberTable.setSelectionForeground(Color.WHITE);
        memberTable.setGridColor(new Color(230, 230, 230));
        
        JTableHeader header = memberTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(52, 73, 94));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 35));
        
        memberTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && memberTable.getSelectedRow() != -1) {
                fillFields();
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(memberTable);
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
        
        // Name
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(labelFont);
        inputPanel.add(nameLabel);
        nameField = new JTextField(20);
        nameField.setFont(fieldFont);
        inputPanel.add(nameField);
        
        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(labelFont);
        inputPanel.add(emailLabel);
        emailField = new JTextField(20);
        emailField.setFont(fieldFont);
        inputPanel.add(emailField);
        
        // Phone
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setFont(labelFont);
        inputPanel.add(phoneLabel);
        phoneField = new JTextField(12);
        phoneField.setFont(fieldFont);
        inputPanel.add(phoneField);
        
        // Membership ID
        JLabel membershipLabel = new JLabel("Membership ID:");
        membershipLabel.setFont(labelFont);
        inputPanel.add(membershipLabel);
        membershipIdField = new JTextField(10);
        membershipIdField.setFont(fieldFont);
        inputPanel.add(membershipIdField);
        
        // Buttons
        JButton addBtn = new ModernButton("Add", new Color(46, 204, 113));
        addBtn.setPreferredSize(new Dimension(80, 30));
        addBtn.addActionListener(e -> addMember());
        inputPanel.add(addBtn);
        
        JButton updateBtn = new ModernButton("Update", new Color(241, 196, 15));
        updateBtn.setPreferredSize(new Dimension(80, 30));
        updateBtn.addActionListener(e -> updateMember());
        inputPanel.add(updateBtn);
        
        JButton deleteBtn = new ModernButton("Delete", new Color(231, 76, 60));
        deleteBtn.setPreferredSize(new Dimension(80, 30));
        deleteBtn.addActionListener(e -> deleteMember());
        inputPanel.add(deleteBtn);
        
        JButton clearBtn = new ModernButton("Clear", new Color(149, 165, 166));
        clearBtn.setPreferredSize(new Dimension(80, 30));
        clearBtn.addActionListener(e -> clearFields());
        inputPanel.add(clearBtn);
        
        add(inputPanel, BorderLayout.SOUTH);
    }
    
    private void loadMembers() {
        try {
            tableModel.setRowCount(0);
            for (Member member : dbManager.getAllMembers()) {
                tableModel.addRow(new Object[]{
                    member.getId(),
                    member.getName(),
                    member.getEmail(),
                    member.getPhone(),
                    member.getMembershipId(),
                    member.getJoinDate()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading members: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void addMember() {
        if (!validateFields()) return;
        
        try {
            Member member = new Member(
                nameField.getText().trim(),
                emailField.getText().trim(),
                phoneField.getText().trim(),
                membershipIdField.getText().trim()
            );
            dbManager.addMember(member);
            loadMembers();
            clearFields();
            parentFrame.refreshDashboard();
            JOptionPane.showMessageDialog(this, "Member added successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error adding member: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateMember() {
        int row = memberTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a member to update", 
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validateFields()) return;
        
        try {
            int id = (int) tableModel.getValueAt(row, 0);
            Member member = new Member(
                id,
                nameField.getText().trim(),
                emailField.getText().trim(),
                phoneField.getText().trim(),
                membershipIdField.getText().trim(),
                java.time.LocalDate.parse(tableModel.getValueAt(row, 5).toString())
            );
            dbManager.updateMember(member);
            loadMembers();
            clearFields();
            JOptionPane.showMessageDialog(this, "Member updated successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error updating member: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteMember() {
        int row = memberTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a member to delete", 
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this member?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int id = (int) tableModel.getValueAt(row, 0);
                dbManager.deleteMember(id);
                loadMembers();
                clearFields();
                parentFrame.refreshDashboard();
                JOptionPane.showMessageDialog(this, "Member deleted successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error deleting member: " + e.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void fillFields() {
        int row = memberTable.getSelectedRow();
        nameField.setText(tableModel.getValueAt(row, 1).toString());
        emailField.setText(tableModel.getValueAt(row, 2).toString());
        phoneField.setText(tableModel.getValueAt(row, 3).toString());
        membershipIdField.setText(tableModel.getValueAt(row, 4).toString());
    }
    
    private void clearFields() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        membershipIdField.setText("");
        searchField.setText("");
        memberTable.clearSelection();
    }
    
    private void searchMembers() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadMembers();
            return;
        }
        try {
            tableModel.setRowCount(0);
            for (Member member : dbManager.getAllMembers()) {
                if (member.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                    member.getEmail().toLowerCase().contains(keyword.toLowerCase()) ||
                    member.getPhone().contains(keyword) ||
                    member.getMembershipId().toLowerCase().contains(keyword.toLowerCase())) {
                    tableModel.addRow(new Object[]{
                        member.getId(),
                        member.getName(),
                        member.getEmail(),
                        member.getPhone(),
                        member.getMembershipId(),
                        member.getJoinDate()
                    });
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error searching members: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private boolean validateFields() {
        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter member name", 
                "Validation Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (emailField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter email", 
                "Validation Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (membershipIdField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter membership ID", 
                "Validation Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
