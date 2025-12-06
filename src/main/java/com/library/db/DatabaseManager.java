package com.library.db;

import com.library.model.Book;
import com.library.model.Member;
import com.library.model.Transaction;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:library.db";
    private Connection connection;
    
    public DatabaseManager() {
        try {
            connection = DriverManager.getConnection(DB_URL);
            initDatabase();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void initDatabase() throws SQLException {
        String createBooksTable = "CREATE TABLE IF NOT EXISTS books (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT NOT NULL, " +
                "author TEXT NOT NULL, " +
                "isbn TEXT UNIQUE, " +
                "category TEXT, " +
                "publisher TEXT, " +
                "quantity INTEGER DEFAULT 1, " +
                "available_quantity INTEGER DEFAULT 1, " +
                "added_date TEXT)";
        
        String createMembersTable = "CREATE TABLE IF NOT EXISTS members (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "email TEXT UNIQUE, " +
                "phone TEXT, " +
                "membership_id TEXT UNIQUE, " +
                "join_date TEXT)";
        
        String createTransactionsTable = "CREATE TABLE IF NOT EXISTS transactions (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "book_id INTEGER, " +
                "member_id INTEGER, " +
                "issue_date TEXT, " +
                "due_date TEXT, " +
                "return_date TEXT, " +
                "status TEXT, " +
                "FOREIGN KEY(book_id) REFERENCES books(id), " +
                "FOREIGN KEY(member_id) REFERENCES members(id))";
        
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(createBooksTable);
            stmt.execute(createMembersTable);
            stmt.execute(createTransactionsTable);
        }
    }
    
    // Book operations
    public void addBook(Book book) throws SQLException {
        String sql = "INSERT INTO books (title, author, isbn, category, publisher, quantity, available_quantity, added_date) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setString(3, book.getIsbn());
            pstmt.setString(4, book.getCategory());
            pstmt.setString(5, book.getPublisher());
            pstmt.setInt(6, book.getQuantity());
            pstmt.setInt(7, book.getAvailableQuantity());
            pstmt.setString(8, book.getAddedDate().toString());
            pstmt.executeUpdate();
        }
    }
    
    public List<Book> getAllBooks() throws SQLException {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books ORDER BY id ASC";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("isbn"),
                    rs.getString("category"),
                    rs.getString("publisher"),
                    rs.getInt("quantity"),
                    rs.getInt("available_quantity"),
                    LocalDate.parse(rs.getString("added_date"))
                ));
            }
        }
        return books;
    }
    
    public List<Book> searchBooks(String keyword) throws SQLException {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books WHERE title LIKE ? OR author LIKE ? OR isbn LIKE ? OR category LIKE ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String search = "%" + keyword + "%";
            pstmt.setString(1, search);
            pstmt.setString(2, search);
            pstmt.setString(3, search);
            pstmt.setString(4, search);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                books.add(new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("isbn"),
                    rs.getString("category"),
                    rs.getString("publisher"),
                    rs.getInt("quantity"),
                    rs.getInt("available_quantity"),
                    LocalDate.parse(rs.getString("added_date"))
                ));
            }
        }
        return books;
    }
    
    public void updateBook(Book book) throws SQLException {
        String sql = "UPDATE books SET title=?, author=?, isbn=?, category=?, publisher=?, " +
                    "quantity=?, available_quantity=? WHERE id=?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setString(3, book.getIsbn());
            pstmt.setString(4, book.getCategory());
            pstmt.setString(5, book.getPublisher());
            pstmt.setInt(6, book.getQuantity());
            pstmt.setInt(7, book.getAvailableQuantity());
            pstmt.setInt(8, book.getId());
            pstmt.executeUpdate();
        }
    }
    
    public void deleteBook(int id) throws SQLException {
        String sql = "DELETE FROM books WHERE id=?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
    
    // Member operations
    public void addMember(Member member) throws SQLException {
        String sql = "INSERT INTO members (name, email, phone, membership_id, join_date) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, member.getName());
            pstmt.setString(2, member.getEmail());
            pstmt.setString(3, member.getPhone());
            pstmt.setString(4, member.getMembershipId());
            pstmt.setString(5, member.getJoinDate().toString());
            pstmt.executeUpdate();
        }
    }
    
    public List<Member> getAllMembers() throws SQLException {
        List<Member> members = new ArrayList<>();
        String sql = "SELECT * FROM members ORDER BY id ASC";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                members.add(new Member(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("membership_id"),
                    LocalDate.parse(rs.getString("join_date"))
                ));
            }
        }
        return members;
    }
    
    public void updateMember(Member member) throws SQLException {
        String sql = "UPDATE members SET name=?, email=?, phone=?, membership_id=? WHERE id=?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, member.getName());
            pstmt.setString(2, member.getEmail());
            pstmt.setString(3, member.getPhone());
            pstmt.setString(4, member.getMembershipId());
            pstmt.setInt(5, member.getId());
            pstmt.executeUpdate();
        }
    }
    
    public void deleteMember(int id) throws SQLException {
        String sql = "DELETE FROM members WHERE id=?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
    
    public List<Member> searchMembers(String keyword) throws SQLException {
        List<Member> members = new ArrayList<>();
        String sql = "SELECT * FROM members WHERE name LIKE ? OR email LIKE ? OR phone LIKE ? OR membership_id LIKE ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String search = "%" + keyword + "%";
            pstmt.setString(1, search);
            pstmt.setString(2, search);
            pstmt.setString(3, search);
            pstmt.setString(4, search);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                members.add(new Member(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("membership_id"),
                    LocalDate.parse(rs.getString("join_date"))
                ));
            }
        }
        return members;
    }
    
    // Transaction operations
    public void issueBook(int bookId, int memberId) throws SQLException {
        connection.setAutoCommit(false);
        try {
            String sql = "INSERT INTO transactions (book_id, member_id, issue_date, due_date, status) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                LocalDate issueDate = LocalDate.now();
                LocalDate dueDate = issueDate.plusDays(14);
                pstmt.setInt(1, bookId);
                pstmt.setInt(2, memberId);
                pstmt.setString(3, issueDate.toString());
                pstmt.setString(4, dueDate.toString());
                pstmt.setString(5, "ISSUED");
                pstmt.executeUpdate();
            }
            
            String updateSql = "UPDATE books SET available_quantity = available_quantity - 1 WHERE id = ?";
            try (PreparedStatement pstmt = connection.prepareStatement(updateSql)) {
                pstmt.setInt(1, bookId);
                pstmt.executeUpdate();
            }
            
            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }
    
    public void returnBook(int transactionId) throws SQLException {
        connection.setAutoCommit(false);
        try {
            String sql = "UPDATE transactions SET return_date=?, status=? WHERE id=?";
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, LocalDate.now().toString());
                pstmt.setString(2, "RETURNED");
                pstmt.setInt(3, transactionId);
                pstmt.executeUpdate();
            }
            
            String getBookSql = "SELECT book_id FROM transactions WHERE id=?";
            int bookId;
            try (PreparedStatement pstmt = connection.prepareStatement(getBookSql)) {
                pstmt.setInt(1, transactionId);
                ResultSet rs = pstmt.executeQuery();
                bookId = rs.getInt("book_id");
            }
            
            String updateSql = "UPDATE books SET available_quantity = available_quantity + 1 WHERE id = ?";
            try (PreparedStatement pstmt = connection.prepareStatement(updateSql)) {
                pstmt.setInt(1, bookId);
                pstmt.executeUpdate();
            }
            
            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }
    
    public List<Transaction> getAllTransactions() throws SQLException {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT t.*, b.title as book_title, m.name as member_name " +
                    "FROM transactions t " +
                    "JOIN books b ON t.book_id = b.id " +
                    "JOIN members m ON t.member_id = m.id " +
                    "ORDER BY t.id ASC";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                LocalDate returnDate = rs.getString("return_date") != null ? 
                    LocalDate.parse(rs.getString("return_date")) : null;
                transactions.add(new Transaction(
                    rs.getInt("id"),
                    rs.getInt("book_id"),
                    rs.getInt("member_id"),
                    rs.getString("book_title"),
                    rs.getString("member_name"),
                    LocalDate.parse(rs.getString("issue_date")),
                    LocalDate.parse(rs.getString("due_date")),
                    returnDate,
                    rs.getString("status")
                ));
            }
        }
        return transactions;
    }
    
    public int getTotalBooks() throws SQLException {
        String sql = "SELECT SUM(quantity) as total FROM books";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            return rs.getInt("total");
        }
    }
    
    public int getAvailableBooks() throws SQLException {
        String sql = "SELECT SUM(available_quantity) as total FROM books";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            return rs.getInt("total");
        }
    }
    
    public int getTotalMembers() throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM members";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            return rs.getInt("total");
        }
    }
    
    public int getIssuedBooks() throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM transactions WHERE status='ISSUED'";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            return rs.getInt("total");
        }
    }
    
    public void close() {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
