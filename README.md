# 📚 Library Management System

A comprehensive Java-based Library Management System with modern UI, SQLite database, and complete book tracking functionality. Perfect for college projects and learning Java Swing development.

## ✨ Features

### 📊 Dashboard
- Real-time statistics display
- Total books count
- Available books tracking
- Member management overview
- Active transactions monitoring

### 📖 Book Management
- Add new books with detailed information (Title, Author, ISBN, Category, Publisher, Quantity)
- Update existing book records
- Delete books from inventory
- Search books by title, author, ISBN, or category
- Track total and available quantities
- Automatic date tracking

### 👥 Member Management
- Register new library members
- Update member information
- Delete member records
- Store contact details (Email, Phone)
- Unique membership ID system
- Join date tracking

### 🔄 Transaction Management
- Issue books to members
- Return books with automatic availability update
- 14-day lending period
- Automatic fine calculation (₹5 per day overdue)
- Transaction history tracking
- Real-time status updates

### 🎨 Modern UI Features
- Clean and professional interface
- Color-coded sections for easy navigation
- Responsive table views with sorting
- Form validation
- Success/Error notifications
- Hover effects on buttons
- Professional color scheme

## 🛠️ Technology Stack

- **Language**: Java 11+
- **Database**: SQLite (embedded)
- **UI Framework**: Java Swing
- **Build Tool**: Maven (optional)
- **JDBC Driver**: sqlite-jdbc-3.42.0.0

## 📋 Prerequisites

- Java Development Kit (JDK) 11 or higher
- SQLite JDBC driver (automatically downloaded)

## 🚀 Installation & Running

### Method 1: Using Java directly (No Maven required)

1. **Clone or download the project**

2. **Download SQLite JDBC driver** (if not already present):
```bash
curl -o sqlite-jdbc-3.42.0.0.jar https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.42.0.0/sqlite-jdbc-3.42.0.0.jar
```

3. **Compile the project**:
```bash
javac -cp sqlite-jdbc-3.42.0.0.jar -d bin src/main/java/com/library/model/*.java src/main/java/com/library/db/*.java src/main/java/com/library/ui/*.java src/main/java/com/library/Main.java
```

4. **Run the application**:
```bash
java -cp bin:sqlite-jdbc-3.42.0.0.jar com.library.Main
```

### Method 2: Using Maven

1. **Compile and run**:
```bash
mvn clean compile exec:java -Dexec.mainClass="com.library.Main"
```

2. **Build JAR**:
```bash
mvn clean package
```

## 📁 Project Structure

```
library-management/
├── src/main/java/com/library/
│   ├── Main.java                    # Application entry point
│   ├── model/
│   │   ├── Book.java               # Book entity
│   │   ├── Member.java             # Member entity
│   │   └── Transaction.java        # Transaction entity
│   ├── db/
│   │   └── DatabaseManager.java    # Database operations
│   └── ui/
│       ├── LibraryUI.java          # Main window
│       ├── DashboardPanel.java     # Dashboard view
│       ├── BooksPanel.java         # Book management
│       ├── MembersPanel.java       # Member management
│       ├── TransactionsPanel.java  # Transaction management
│       └── ModernButton.java       # Custom button component
├── library.db                       # SQLite database (auto-created)
├── pom.xml                         # Maven configuration
└── README.md                       # This file
```

## 💡 Usage Guide

### Adding a Book
1. Navigate to the "Books" tab
2. Fill in book details (Title, Author, ISBN, Category, Publisher, Quantity)
3. Click "Add Book"
4. Book appears in the table with current date

### Registering a Member
1. Go to "Members" tab
2. Enter member details (Name, Email, Phone, Membership ID)
3. Click "Add Member"
4. Member is registered with current date

### Issuing a Book
1. Open "Transactions" tab
2. Select an available book from dropdown
3. Select a member from dropdown
4. Click "Issue Book"
5. Due date is automatically set to 14 days from issue date

### Returning a Book
1. In "Transactions" tab, select the issued transaction
2. Click "Return Book"
3. System calculates any overdue fines (₹5/day)
4. Book availability is automatically updated

### Searching Books
1. In "Books" tab, enter search term in search box
2. Click "Search" to filter results
3. Click "Refresh" to show all books

## 🎓 College Project Features

This project demonstrates:
- **Object-Oriented Programming**: Classes, inheritance, encapsulation
- **Database Integration**: CRUD operations with SQLite
- **GUI Development**: Java Swing components and layouts
- **Event Handling**: Button clicks, table selections
- **Data Validation**: Input validation and error handling
- **Business Logic**: Fine calculation, inventory management
- **Modern Design**: Professional UI with color schemes

## 📝 Database Schema

### Books Table
- id (Primary Key)
- title, author, isbn, category, publisher
- quantity, available_quantity
- added_date

### Members Table
- id (Primary Key)
- name, email, phone
- membership_id (Unique)
- join_date

### Transactions Table
- id (Primary Key)
- book_id (Foreign Key)
- member_id (Foreign Key)
- issue_date, due_date, return_date
- status (ISSUED/RETURNED)

## 🔧 Customization

### Changing Fine Rate
Edit `TransactionsPanel.java`, line with fine calculation:
```java
fine = "₹" + (daysOverdue * 5);  // Change 5 to your rate
```

### Changing Loan Period
Edit `DatabaseManager.java`, issueBook method:
```java
LocalDate dueDate = issueDate.plusDays(14);  // Change 14 to desired days
```

### Changing Colors
Edit color values in UI classes:
```java
new Color(52, 152, 219)  // RGB values
```

## 🐛 Troubleshooting

**Issue**: "command not found: mvn"
- **Solution**: Use Method 1 (Java directly) or install Maven

**Issue**: "java.lang.ClassNotFoundException: org.sqlite.JDBC"
- **Solution**: Ensure sqlite-jdbc jar is in classpath

**Issue**: Database locked error
- **Solution**: Close all instances of the application

## 📄 License

This project is open source and available for educational purposes.

## 👨‍💻 Author

Created as a college project demonstrating Java Swing and database integration.

## 🙏 Acknowledgments

- SQLite for the embedded database
- Java Swing for the UI framework
- Maven for dependency management
