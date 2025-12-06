# 📚 Library Management System - User Guide

## 🚀 Getting Started

### Installation

#### Windows
1. Ensure Java is installed (Java 11 or higher)
   - Download from: https://adoptium.net/
2. Double-click `LibraryManagement.jar`
   - Or run `run-library.bat`

#### macOS
1. Ensure Java is installed (Java 11 or higher)
   - Check: Open Terminal and type `java -version`
2. Double-click `LibraryManagement.app`
   - Or double-click `run-library.command`

#### Linux
1. Ensure Java is installed
   ```bash
   sudo apt install openjdk-11-jre  # Ubuntu/Debian
   ```
2. Run the application:
   ```bash
   java -jar LibraryManagement.jar
   ```

---

## 📖 Using the Application

### Dashboard
The main screen shows:
- 📚 Total Books in library
- ✅ Available Books for borrowing
- 👥 Total Members registered
- 📖 Currently Issued Books

### Managing Books

#### Add a New Book
1. Go to **Books** tab
2. Fill in the form at the bottom:
   - Title (required)
   - Author (required)
   - ISBN
   - Category
   - Publisher
   - Quantity (required)
3. Click **Add** button
4. Book appears in the table

#### Search Books
1. Enter search term in the search box
2. Click **Search**
3. Results show matching books by title, author, ISBN, or category

#### Update a Book
1. Click on a book row in the table
2. Details fill in the form below
3. Modify the fields
4. Click **Update** button

#### Delete a Book
1. Select a book from the table
2. Click **Delete** button
3. Confirm deletion

---

### Managing Members

#### Register a New Member
1. Go to **Members** tab
2. Fill in the form:
   - Name (required)
   - Email (required)
   - Phone
   - Membership ID (required, unique)
3. Click **Add** button

#### Search Members
1. Enter search term (name, email, phone, or membership ID)
2. Click **Search**

#### Update Member Information
1. Select a member from the table
2. Modify the details in the form
3. Click **Update**

#### Remove a Member
1. Select a member
2. Click **Delete**
3. Confirm deletion

---

### Managing Transactions

#### Issue a Book
1. Go to **Transactions** tab
2. Select a book from the dropdown (shows available books only)
3. Select a member from the dropdown
4. Click **Issue Book**
5. Book is issued for 14 days

#### Return a Book
1. Find the transaction in the table
2. Select the row (must be status: ISSUED)
3. Click **Return Book**
4. Book availability is automatically updated

#### Search Transactions
1. Enter search term (book title, member name, or status)
2. Click **Search**

---

## 💡 Tips & Tricks

### Keyboard Shortcuts
- **Tab**: Move between fields
- **Enter**: Submit form (when in a text field)
- **Escape**: Clear selection

### Best Practices
1. **Regular Backups**: Copy `library.db` file regularly
2. **Unique ISBNs**: Use unique ISBN for each book
3. **Membership IDs**: Use a consistent format (e.g., MEM001, MEM002)
4. **Search**: Use partial terms for better results

### Data Management
- **Database Location**: `library.db` in the application folder
- **Backup**: Copy `library.db` to a safe location
- **Restore**: Replace `library.db` with your backup

---

## 🔧 Troubleshooting

### Application Won't Start
**Problem**: Double-clicking does nothing
**Solution**: 
1. Check if Java is installed: `java -version`
2. Install Java from https://adoptium.net/
3. Try running from terminal: `java -jar LibraryManagement.jar`

### Buttons Not Visible
**Problem**: Can't see Add/Update/Delete buttons
**Solution**:
1. Maximize the window
2. Scroll down in the tab
3. Resize the window to be larger

### Database Locked Error
**Problem**: "Database is locked" message
**Solution**:
1. Close all instances of the application
2. Restart the application
3. If persists, restart your computer

### Can't Add Book/Member
**Problem**: Nothing happens when clicking Add
**Solution**:
1. Check all required fields are filled
2. Ensure Quantity is a number
3. Check for duplicate ISBN or Membership ID

---

## 📊 Reports & Statistics

### View Statistics
- Dashboard shows real-time counts
- Click **Refresh** to update numbers

### Export Data
Currently, data is stored in SQLite database (`library.db`)
- Use SQLite browser to export to CSV/Excel
- Download: https://sqlitebrowser.org/

---

## 🔒 Data Privacy

- All data is stored locally on your computer
- No internet connection required
- No data is sent to external servers
- Database file: `library.db`

---

## 📞 Support

### Common Questions

**Q: Can multiple users access simultaneously?**
A: No, this is a single-user desktop application. For multi-user, consider the web version.

**Q: Can I use this on mobile?**
A: Not directly. This is a desktop application. See DEPLOYMENT.md for mobile options.

**Q: How do I backup my data?**
A: Copy the `library.db` file to a safe location.

**Q: Can I customize the loan period?**
A: Yes, but requires code modification. Default is 14 days.

---

## 🎓 For College Projects

### Presentation Tips
1. Start with Dashboard to show overview
2. Demonstrate adding a book
3. Register a member
4. Issue a book to show the workflow
5. Return the book
6. Show search functionality
7. Highlight the statistics update

### Key Features to Mention
- ✅ Complete CRUD operations
- ✅ Search functionality
- ✅ Real-time statistics
- ✅ Data validation
- ✅ User-friendly interface
- ✅ SQLite database integration
- ✅ Transaction management

---

## 📝 Version History

### Version 1.0
- Initial release
- Books, Members, Transactions management
- Dashboard with statistics
- Search functionality
- SQLite database

---

## 🙏 Credits

Developed as a college project demonstrating:
- Java Swing GUI development
- Database integration with JDBC
- Object-oriented programming
- MVC architecture
- Event-driven programming
