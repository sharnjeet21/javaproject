package com.library.ui;

import com.library.db.DatabaseManager;
import com.library.model.Book;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.SQLException;

public class BooksPanel extends JPanel {
    private DatabaseManager dbManager;
    private LibraryUI parentFrame;
    private JTable bookTable;
    private DefaultTableModel tableModel;
    private JTextField titleField, authorField, isbnField, categoryField, publisherField, quantityField, searchField;
    
    public BooksPanel(DatabaseManager dbManager, LibraryUI parentFrame) {
        this.dbManager = dbManager;
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout(5, 5));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initComponents();
        loadBooks();
    }
    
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
        searchBtn.addActionListener(e -> searchBooks());
        
        JButton refreshBtn = new ModernButton("Refresh", new Color(149, 165, 166));
        refreshBtn.addActionListener(e -> loadBooks());
        
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(refreshBtn);
        
        topPanel.add(searchPanel, BorderLayout.WEST);
        add(topPanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"ID", "Title", "Author", "ISBN", "Category", "Publisher", "Total Qty", "Available", "Added Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        bookTable = new JTable(tableModel);
        bookTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        bookTable.setRowHeight(30);
        bookTable.setSelectionBackground(new Color(52, 152, 219));
        bookTable.setSelectionForeground(Color.WHITE);
        bookTable.setGridColor(new Color(230, 230, 230));
        
        JTableHeader header = bookTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(52, 73, 94));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 35));
        
        bookTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && bookTable.getSelectedRow() != -1) {
                fillFields();
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(bookTable);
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
        
        // Title
        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setFont(labelFont);
        inputPanel.add(titleLabel);
        titleField = new JTextField(15);
        titleField.setFont(fieldFont);
        inputPanel.add(titleField);
        
        // Author
        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setFont(labelFont);
        inputPanel.add(authorLabel);
        authorField = new JTextField(12);
        authorField.setFont(fieldFont);
        inputPanel.add(authorField);
        
        // ISBN
        JLabel isbnLabel = new JLabel("ISBN:");
        isbnLabel.setFont(labelFont);
        inputPanel.add(isbnLabel);
        isbnField = new JTextField(12);
        isbnField.setFont(fieldFont);
        inputPanel.add(isbnField);
        
        // Category
        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setFont(labelFont);
        inputPanel.add(categoryLabel);
        categoryField = new JTextField(10);
        categoryField.setFont(fieldFont);
        inputPanel.add(categoryField);
        
        // Publisher
        JLabel publisherLabel = new JLabel("Publisher:");
        publisherLabel.setFont(labelFont);
        inputPanel.add(publisherLabel);
        publisherField = new JTextField(10);
        publisherField.setFont(fieldFont);
        inputPanel.add(publisherField);
        
        // Quantity
        JLabel quantityLabel = new JLabel("Qty:");
        quantityLabel.setFont(labelFont);
        inputPanel.add(quantityLabel);
        quantityField = new JTextField(5);
        quantityField.setFont(fieldFont);
        inputPanel.add(quantityField);
        
        // Buttons
        JButton addBtn = new ModernButton("Add", new Color(46, 204, 113));
        addBtn.setPreferredSize(new Dimension(80, 30));
        addBtn.addActionListener(e -> addBook());
        inputPanel.add(addBtn);
        
        JButton updateBtn = new ModernButton("Update", new Color(241, 196, 15));
        updateBtn.setPreferredSize(new Dimension(80, 30));
        updateBtn.addActionListener(e -> updateBook());
        inputPanel.add(updateBtn);
        
        JButton deleteBtn = new ModernButton("Delete", new Color(231, 76, 60));
        deleteBtn.setPreferredSize(new Dimension(80, 30));
        deleteBtn.addActionListener(e -> deleteBook());
        inputPanel.add(deleteBtn);
        
        JButton clearBtn = new ModernButton("Clear", new Color(149, 165, 166));
        clearBtn.setPreferredSize(new Dimension(80, 30));
        clearBtn.addActionListener(e -> clearFields());
        inputPanel.add(clearBtn);
        
        add(inputPanel, BorderLayout.SOUTH);
    }
    
    private void loadBooks() {
        try {
            tableModel.setRowCount(0);
            for (Book book : dbManager.getAllBooks()) {
                tableModel.addRow(new Object[]{
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getIsbn(),
                    book.getCategory(),
                    book.getPublisher(),
                    book.getQuantity(),
                    book.getAvailableQuantity(),
                    book.getAddedDate()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading books: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void searchBooks() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadBooks();
            return;
        }
        try {
            tableModel.setRowCount(0);
            for (Book book : dbManager.searchBooks(keyword)) {
                tableModel.addRow(new Object[]{
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getIsbn(),
                    book.getCategory(),
                    book.getPublisher(),
                    book.getQuantity(),
                    book.getAvailableQuantity(),
                    book.getAddedDate()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error searching books: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void addBook() {
        if (!validateFields()) return;
        
        try {
            Book book = new Book(
                titleField.getText().trim(),
                authorField.getText().trim(),
                isbnField.getText().trim(),
                categoryField.getText().trim(),
                publisherField.getText().trim(),
                Integer.parseInt(quantityField.getText().trim())
            );
            dbManager.addBook(book);
            loadBooks();
            clearFields();
            parentFrame.refreshDashboard();
            JOptionPane.showMessageDialog(this, "Book added successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error adding book: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateBook() {
        int row = bookTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to update", 
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validateFields()) return;
        
        try {
            int id = (int) tableModel.getValueAt(row, 0);
            int currentAvailable = (int) tableModel.getValueAt(row, 7);
            int newQuantity = Integer.parseInt(quantityField.getText().trim());
            int currentTotal = (int) tableModel.getValueAt(row, 6);
            int newAvailable = currentAvailable + (newQuantity - currentTotal);
            
            Book book = new Book(
                id,
                titleField.getText().trim(),
                authorField.getText().trim(),
                isbnField.getText().trim(),
                categoryField.getText().trim(),
                publisherField.getText().trim(),
                newQuantity,
                newAvailable,
                java.time.LocalDate.parse(tableModel.getValueAt(row, 8).toString())
            );
            dbManager.updateBook(book);
            loadBooks();
            clearFields();
            parentFrame.refreshDashboard();
            JOptionPane.showMessageDialog(this, "Book updated successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error updating book: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteBook() {
        int row = bookTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to delete", 
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this book?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int id = (int) tableModel.getValueAt(row, 0);
                dbManager.deleteBook(id);
                loadBooks();
                clearFields();
                parentFrame.refreshDashboard();
                JOptionPane.showMessageDialog(this, "Book deleted successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error deleting book: " + e.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void fillFields() {
        int row = bookTable.getSelectedRow();
        titleField.setText(tableModel.getValueAt(row, 1).toString());
        authorField.setText(tableModel.getValueAt(row, 2).toString());
        isbnField.setText(tableModel.getValueAt(row, 3).toString());
        categoryField.setText(tableModel.getValueAt(row, 4).toString());
        publisherField.setText(tableModel.getValueAt(row, 5).toString());
        quantityField.setText(tableModel.getValueAt(row, 6).toString());
    }
    
    private void clearFields() {
        titleField.setText("");
        authorField.setText("");
        isbnField.setText("");
        categoryField.setText("");
        publisherField.setText("");
        quantityField.setText("");
        searchField.setText("");
        bookTable.clearSelection();
    }
    
    private boolean validateFields() {
        if (titleField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter book title", 
                "Validation Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (authorField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter author name", 
                "Validation Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            int qty = Integer.parseInt(quantityField.getText().trim());
            if (qty <= 0) {
                JOptionPane.showMessageDialog(this, "Quantity must be greater than 0", 
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid quantity", 
                "Validation Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
